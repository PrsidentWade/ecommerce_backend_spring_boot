package org.president.ecommerce.DTO.Response;

import jakarta.validation.constraints.Email;
import lombok.Data;

@Data
public class FournisseurDTO {
    private Long id;
    private String firstname;
    private String lastname;
    private String email;
    private String adresse;
}
