package com.store.pulse_pos_backend.service.impliments;

import com.store.pulse_pos_backend.Entity.CategoryEntity;
import com.store.pulse_pos_backend.io.req.CategoryReq;
import com.store.pulse_pos_backend.io.res.CategoryRes;
import com.store.pulse_pos_backend.repository.CategoryRepo;
import com.store.pulse_pos_backend.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoryServiceImp implements CategoryService {

    private final CategoryRepo category ;
    private final FileUploadServiceImp fileUploadServiceImp;

    @Override
    public CategoryRes createCategory(CategoryReq categoryReq, MultipartFile file) {

        CategoryEntity newCategory = convertToEntity(categoryReq);
        newCategory.setImgUrl(fileUploadServiceImp.fileS3Upload("category",file));
        newCategory = category.save(newCategory);
        return convertToRes(newCategory);
    }

    @Override
    public List<CategoryRes> getAllCategory() {
        return category.findAll()
                .stream()
                .map((e->convertToRes(e)))
                .collect(Collectors.toList());

    }

    @Override
    public String deleteCategory(String id) {

        CategoryEntity categoryEntity = category.findByCategoryId(id)
                .orElseThrow(()->new RuntimeException("Category not found") );

        if(!categoryEntity.getImgUrl().isEmpty()){
             fileUploadServiceImp.deleteS3File(categoryEntity.getImgUrl());
        }

        category.deleteById(categoryEntity.getId());

        return "Deleted successfully";
    }

    private CategoryRes convertToRes(CategoryEntity newCategory) {

        return CategoryRes.builder()
                .categoryId(newCategory.getCategoryId())
                .name(newCategory.getName())
                .imgUrl(newCategory.getImgUrl())
                .bgColor(newCategory.getBgColor())
                .description(newCategory.getDescription())
                .createdAt(newCategory.getCreatedAt())
                .updatedAt(newCategory.getUpdatedAt())
                .build();
    }

    private CategoryEntity convertToEntity(CategoryReq categoryReq) {

        return  CategoryEntity.builder()
                .categoryId(UUID.randomUUID().toString())
                .bgColor(categoryReq.getBgColor())
                .name(categoryReq.getName())
                .description(categoryReq.getDescription())
                .imgUrl(categoryReq.getImgUrl())
                .build();
    }
}
