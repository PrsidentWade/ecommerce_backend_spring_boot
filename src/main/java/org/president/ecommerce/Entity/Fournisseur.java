package org.president.ecommerce.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.List;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Fournisseur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotNull(message = "Le fisrtname est obligatoire")
    private String firstname;
    @NotNull(message = "Le Lastname est obligatoire")
    private String lastname;
    @Email
    private String email;
    private String adresse;
    @OneToMany(mappedBy = "fournisseur")
    private List<Product> products;
}
