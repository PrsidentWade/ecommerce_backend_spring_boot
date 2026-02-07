package org.president.ecommerce.Service;

import lombok.RequiredArgsConstructor;
import org.president.ecommerce.DTO.Request.ProductRequest;
import org.president.ecommerce.DTO.Response.ProductDTO;
import org.president.ecommerce.Entity.Category;
import org.president.ecommerce.Entity.Fournisseur;
import org.president.ecommerce.Entity.Product;
import org.president.ecommerce.Mapper.ProductMapper;
import org.president.ecommerce.Repository.CategoryRepository;
import org.president.ecommerce.Repository.FournisseurRepository;
import org.president.ecommerce.Repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class ProductService implements ProductImpl{
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final FournisseurRepository fournisseurRepository;
    private final ProductMapper productMapper;
    @Override
    public List<ProductDTO> getAll() {
        return productRepository.findAll()
                .stream()
                .map(productMapper::toDto)
                .toList();
    }

    @Override
    public ProductDTO create(ProductRequest request) {
        //
        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category n'existe pas"));
        Fournisseur fournisseur = fournisseurRepository.findById(request.getFournisseurId())
                .orElseThrow(() -> new RuntimeException("Fournisseur non trouver"));

        Product product = productMapper.toEntity(request);
        product.setCategory(category);
        product.setFournisseur(fournisseur);
        Product saved = productRepository.save(product);
        return productMapper.toDto(saved);
    }

    @Override
    public ProductDTO getById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product non trouver"));
        return productMapper.toDto(product);
    }

    @Override
    public ProductDTO update(Long id, ProductRequest request) {
        Product existeproduct = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit non trouver"));
        Fournisseur fournisseur = fournisseurRepository.findById(request.getFournisseurId())
                .orElseThrow(()-> new RuntimeException("Fournisseur non Trouver"));
        Category category = categoryRepository.findById(request.getFournisseurId())
                .orElseThrow(()-> new RuntimeException("Category non trouver"));

        existeproduct.setName(request.getName());
        existeproduct.setQuantity(request.getQuantity());
        existeproduct.setDescription(request.getDescription());
        existeproduct.setStock(request.getStock());
        existeproduct.setPrice(request.getPrice());
        existeproduct.setFournisseur(fournisseur);
        existeproduct.setCategory(category);
        Product updatproduct = productRepository.save(existeproduct);
        return productMapper.toDto(updatproduct);
    }

    @Override
    public void delete(Long id) {
        Product exist = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cette product n'existe pas"));
        productRepository.delete(exist);

    }

    @Override
    public List<ProductDTO> searchProduct(String keyword) {
        List<Product> products = productRepository.searchProduct(keyword);
        return products.stream()
                .map(productMapper::toDto)
                .toList();
    }
}
