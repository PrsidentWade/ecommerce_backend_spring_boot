package org.president.ecommerce.Service;

import lombok.RequiredArgsConstructor;
import org.president.ecommerce.DTO.Request.FournisseurRequest;
import org.president.ecommerce.DTO.Response.FournisseurDTO;
import org.president.ecommerce.Entity.Fournisseur;
import org.president.ecommerce.Mapper.FournisseurMapper;
import org.president.ecommerce.Repository.FournisseurRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class FournisseurService implements FournisseurImpl{
    private final FournisseurRepository fournisseurRepository;
    private final FournisseurMapper fournisseurMapper;
    @Override
    public List<FournisseurDTO> getAll() {
        return fournisseurRepository.findAll()
                .stream()
                .map(fournisseurMapper::toDto)
                .toList();
    }

    @Override
    public FournisseurDTO create(FournisseurRequest request) {
        if(fournisseurRepository.existsByEmail(request.getEmail())){
              throw new RuntimeException("cette email existe deja");
        }
        Fournisseur fournisseur = fournisseurMapper.toEntity(request);
        Fournisseur savedFour = fournisseurRepository.save(fournisseur);
        return fournisseurMapper.toDto(savedFour);
    }

    @Override
    public FournisseurDTO getById(Long id) {
        Fournisseur fournisseur = fournisseurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Fournisseur non trouver"));
        return fournisseurMapper.toDto(fournisseur);
    }

    @Override
    public FournisseurDTO update(Long id, FournisseurRequest request) {
        Fournisseur existeFoourn = fournisseurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Fourniseur non Trouver !!!"));

        //Verifier si le mail est attribuer ou non
        if(request.getEmail() != null && !request.getEmail().equals(existeFoourn.getEmail()) && fournisseurRepository.existsByEmail(request.getEmail())){
            throw new RuntimeException("Cette email "+request.getEmail()+"existe deja !!!");
        }

        // update Fournisseur
        existeFoourn.setFirstname(request.getFirstname());
        existeFoourn.setLastname(request.getLastname());
        existeFoourn.setEmail(request.getEmail());
        existeFoourn.setAdresse(request.getAdresse());

        return fournisseurMapper.toDto(existeFoourn);
    }

    @Override
    public void delete(Long id) {
        Fournisseur fournisseur = fournisseurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Fournisseur Non trouver"));
        fournisseurRepository.delete(fournisseur);
    }
}
