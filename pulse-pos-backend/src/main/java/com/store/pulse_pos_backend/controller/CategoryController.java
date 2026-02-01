package com.store.pulse_pos_backend.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.store.pulse_pos_backend.io.req.CategoryReq;
import com.store.pulse_pos_backend.io.res.CategoryRes;
import com.store.pulse_pos_backend.service.impliments.CategoryServiceImp;
import jakarta.servlet.annotation.HttpConstraint;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/category")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryServiceImp categoryService;

    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
    public CategoryRes createCategory(@RequestPart("category") String categoryReq, @RequestPart("file") MultipartFile file){
        ObjectMapper objectMapper = new ObjectMapper();
        CategoryReq req = null;
        try{
            req = objectMapper.readValue(categoryReq,CategoryReq.class);
        }catch (JsonProcessingException e){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"json error");
        }
        return categoryService.createCategory(req,file);
    }

    @GetMapping("/all-categories")
    public List<CategoryRes> getAllCategory(){
        return categoryService.getAllCategory();
    }

    @DeleteMapping("/delete/{id}")
    public String deleteCategory(@PathVariable String id){
        return categoryService.deleteCategory(id);
    }


}
