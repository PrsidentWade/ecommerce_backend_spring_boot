package org.president.ecommerce.DTO.Request;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
@Data

public class ProductRequest {

    private String name;
    private String description;
    private Integer quantity;
    private BigDecimal stock;
    private Double price;
    private Long categoryId;
    private Long fournisseurId;
}
