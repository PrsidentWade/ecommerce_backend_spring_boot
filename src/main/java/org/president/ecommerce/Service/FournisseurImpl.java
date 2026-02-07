package org.president.ecommerce.Service;

import org.president.ecommerce.DTO.Request.FournisseurRequest;
import org.president.ecommerce.DTO.Response.FournisseurDTO;

import java.util.List;

public interface FournisseurImpl {
    List<FournisseurDTO> getAll();
    FournisseurDTO create(FournisseurRequest request);
    FournisseurDTO getById(Long id);
    FournisseurDTO update(Long id, FournisseurRequest request);
    void delete(Long id);
}
