package org.president.ecommerce.Controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.president.ecommerce.DTO.Request.FournisseurRequest;
import org.president.ecommerce.DTO.Response.FournisseurDTO;
import org.president.ecommerce.Service.FournisseurService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("Api/Founisseur")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class FournisseurController {
    private final FournisseurService fournisseurService;
    @GetMapping
    public List<FournisseurDTO> getAll(){
        return fournisseurService.getAll();
    }
    @PostMapping
    public FournisseurDTO create(@RequestBody FournisseurRequest dto){
        return fournisseurService.create(dto);
    }
    @GetMapping("{id}")
    public FournisseurDTO getById(@PathVariable Long id){
        return fournisseurService.getById(id);
    }
    @PutMapping("{id}")
    public FournisseurDTO update(@PathVariable Long id,@RequestBody FournisseurRequest request){
        return fournisseurService.update(id,request);
    }
    @DeleteMapping("{id}")
    void  delete(@PathVariable Long id){
        fournisseurService.delete(id);
    }

}
