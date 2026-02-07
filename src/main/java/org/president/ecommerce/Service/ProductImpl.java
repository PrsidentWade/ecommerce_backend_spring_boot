package org.president.ecommerce.Service;

import org.president.ecommerce.DTO.Request.ProductRequest;
import org.president.ecommerce.DTO.Response.ProductDTO;

import java.util.List;

public interface ProductImpl {
    List<ProductDTO> getAll();
    ProductDTO create(ProductRequest request);
    ProductDTO getById(Long id);
    ProductDTO update(Long id,ProductRequest request);
    void delete(Long id);
    List<ProductDTO> searchProduct(String keyword);

}
