package com.emmanuelanene.BukaExpress.category.services;

import com.emmanuelanene.BukaExpress.category.dtos.CategoryDTO;
import com.emmanuelanene.BukaExpress.response.Response;

import java.util.List;

public interface CategoryService {

    Response<CategoryDTO> addCategory(CategoryDTO categoryDTO);

    Response<CategoryDTO> updateCategory(CategoryDTO categoryDTO);

    Response<CategoryDTO> getCategoryById(Long id);

    Response<List<CategoryDTO>> getAllCategories();

    Response<?> deleteCategory(Long id);
}