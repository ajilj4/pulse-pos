package com.store.pulse_pos_backend.service;


import com.store.pulse_pos_backend.io.req.CategoryReq;
import com.store.pulse_pos_backend.io.res.CategoryRes;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface CategoryService {

    CategoryRes createCategory(CategoryReq categoryReq, MultipartFile file);

    List<CategoryRes> getAllCategory();

    String deleteCategory(String id);


}
