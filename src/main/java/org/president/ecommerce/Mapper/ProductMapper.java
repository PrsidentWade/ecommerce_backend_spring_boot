package org.president.ecommerce.Mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.president.ecommerce.DTO.Request.ProductRequest;
import org.president.ecommerce.DTO.Response.ProductDTO;
import org.president.ecommerce.Entity.Product;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    @Mapping(source = "category.id", target = "categoryId")
    @Mapping(source = "fournisseur.id", target = "fournisseurId")
    @Mapping(source = "category.name", target = "categoryName")
    ProductDTO toDto(Product product);

    @Mapping(source = "categoryId", target = "category.id")
    @Mapping(source = "fournisseurId", target = "fournisseur.id")
    Product toEntity(ProductRequest productDTO);
}
