package tn.esprit.autoloc.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

/** Données envoyées par le client de l'API (POST / PUT). Email et téléphone sont facultatifs. */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClientRequestDto {

    @NotBlank(message = "Le nom est obligatoire")
    @Size(max = 50)
    private String nom;

    @NotBlank(message = "Le prénom est obligatoire")
    @Size(max = 50)
    private String prenom;

    @Email(message = "Format d'email invalide")
    @Size(max = 100)
    private String email;          // facultatif

    @Size(max = 20)
    private String telephone;      // facultatif

    @NotBlank(message = "Le numéro de permis est obligatoire")
    @Size(max = 30)
    private String numPermis;

    private LocalDate dateInscription;   // facultatif : date du jour par défaut
}
