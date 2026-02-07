package org.president.ecommerce.Service;

import lombok.RequiredArgsConstructor;
import org.president.ecommerce.DTO.Request.CategoryRequest;
import org.president.ecommerce.DTO.Response.CategoryDTO;
import org.president.ecommerce.Entity.Category;
import org.president.ecommerce.Mapper.CategoryMapper;
import org.president.ecommerce.Repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CategoryService implements CategoryImpl{
    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;
    @Override
    public List<CategoryDTO> getAll() {
        return categoryRepository.findAll()
                .stream()
                .map(categoryMapper::toDto)
                .toList();
    }

    @Override
    public CategoryDTO create(CategoryRequest request) {
        if(categoryRepository.existsByName(request.getName())){
            throw new RuntimeException("Cette categorie existe deja !!");
        }
        Category category = categoryMapper.toEntity(request);
        Category saveCategory = categoryRepository.save(category);
        return categoryMapper.toDto(saveCategory);
    }

    @Override
    public CategoryDTO getById(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Category non Trouver"));
        return categoryMapper.toDto(category);
    }

    @Override
    public CategoryDTO update(Long id, CategoryRequest request) {
        Category existedCategory = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categorie non trouver"));

//        // verifier si le nom est attribue
//        if(request.getName().equals(existedCategory.getName()) && categoryRepository.existsByName(request.getName())){
//            throw new RuntimeException("Ce non est deja attribuer");
//        }

        if (request.getName() != null && !request.getName().equals(existedCategory.getName()) && categoryRepository.existsByName(request.getName())) {
            throw new RuntimeException("CETTE Name est deja attribuer '" +
                    request.getName() + "' existe déjà");
        }

        existedCategory.setName(request.getName());
        existedCategory.setDescription(request.getDescription());
        // update categorie
        Category categoryUpd = categoryRepository.save(existedCategory);
        return categoryMapper.toDto(categoryUpd);
    }

    @Override
    public void delete(Long id) {
       Category category = categoryRepository.findById(id)
               .orElseThrow(() -> new RuntimeException("Cette categorie n'existe pas"));

       categoryRepository.delete(category);
    }
}
