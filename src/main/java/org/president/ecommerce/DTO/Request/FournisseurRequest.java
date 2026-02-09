package org.president.ecommerce.DTO.Request;

import jakarta.validation.constraints.Email;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data

public class FournisseurRequest {

    private String firstname;
    private String lastname;
    @Email
    private String email;
    private String adresse;
}
