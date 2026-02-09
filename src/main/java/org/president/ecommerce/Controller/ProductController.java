package org.president.ecommerce.Controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.president.ecommerce.DTO.Request.ProductRequest;
import org.president.ecommerce.DTO.Response.ProductDTO;
import org.president.ecommerce.Service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("Api/product")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class ProductController {
    private final ProductService productService;

    @GetMapping
    public List<ProductDTO> getAll(){
        return productService.getAll();
    }
    @PostMapping
    public ProductDTO create(@RequestBody ProductRequest dto){
        return productService.create(dto);
    }
    @GetMapping("{id}")
    public ProductDTO getById(@PathVariable Long id){
        return productService.getById(id);
    }
    @PutMapping("{id}")
    public ProductDTO update(@PathVariable Long id, @RequestBody ProductRequest request){
        return productService.update(id,request);
    }
    @DeleteMapping("{id}")
    void delete(@PathVariable Long id){
        productService.delete(id);
    }
    @GetMapping("/search")
    public List<ProductDTO> searchProduct(@RequestParam String keyword){
        return productService.searchProduct(keyword);
    }
}
