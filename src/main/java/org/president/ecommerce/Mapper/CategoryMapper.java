package org.president.ecommerce.Mapper;

import org.mapstruct.Mapper;
import org.president.ecommerce.DTO.Request.CategoryRequest;
import org.president.ecommerce.DTO.Response.CategoryDTO;
import org.president.ecommerce.Entity.Category;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    CategoryDTO toDto(Category category);

    Category toEntity(CategoryRequest dto);
}
