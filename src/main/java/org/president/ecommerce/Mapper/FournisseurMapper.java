package org.president.ecommerce.Mapper;

import org.mapstruct.Mapper;
import org.president.ecommerce.DTO.Request.FournisseurRequest;
import org.president.ecommerce.DTO.Response.FournisseurDTO;
import org.president.ecommerce.Entity.Fournisseur;

@Mapper(componentModel = "spring")
public interface FournisseurMapper {
    FournisseurDTO toDto(Fournisseur fournisseur);

    Fournisseur toEntity(FournisseurRequest dto);

}
