package org.president.ecommerce.Service;

import org.president.ecommerce.DTO.Request.CategoryRequest;
import org.president.ecommerce.DTO.Response.CategoryDTO;

import java.util.List;

public interface CategoryImpl {
    List<CategoryDTO> getAll();
    CategoryDTO create(CategoryRequest request);
    CategoryDTO getById(Long id);
    CategoryDTO update(Long id, CategoryRequest request);
    void delete(Long id);
}
