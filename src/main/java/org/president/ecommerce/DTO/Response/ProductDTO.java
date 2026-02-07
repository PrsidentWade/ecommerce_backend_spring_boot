package org.president.ecommerce.DTO.Response;

import lombok.Data;

import java.math.BigDecimal;
@Data
public class ProductDTO {
    private long id;
    private String name;
    private String description;
    private Integer quantity;
    private BigDecimal stock;
    private Double price;
    private Long categoryId;
    private Long fournisseurId;
    private String categoryName;
}
