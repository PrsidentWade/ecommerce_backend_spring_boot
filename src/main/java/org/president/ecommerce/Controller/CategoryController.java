package org.president.ecommerce.Controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.president.ecommerce.DTO.Request.CategoryRequest;
import org.president.ecommerce.DTO.Response.CategoryDTO;
import org.president.ecommerce.Service.CategoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/category")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;

    @GetMapping("/all")
    public List<CategoryDTO> getAll(){
      return categoryService.getAll();
    }
    @PostMapping
    public CategoryDTO create(@RequestBody CategoryRequest request){
        return categoryService.create(request);
    }
    @GetMapping("{id}")
    public CategoryDTO getById(@PathVariable Long id){
        return categoryService.getById(id);
    }
    @PutMapping("{id}")
    public CategoryDTO update(@PathVariable Long id,@RequestBody CategoryRequest categoryRequest){
        return categoryService.update(id, categoryRequest);
    }
    @DeleteMapping("{id}")
    void delete(Long id){
        categoryService.delete(id);
    }
}
