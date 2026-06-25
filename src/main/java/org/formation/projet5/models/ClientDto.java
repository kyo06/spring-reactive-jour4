package org.formation.projet5.models;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table("client")
public class ClientDto {

    @Id
    private Integer id;

    @NotBlank
    private String name;

    @Email
    private String email;

    @NotBlank
    @Size(min = 8)
    private String password;

    @NotBlank
    private String phone;

    @NotBlank
    private String address;

    /**
     * Champ non persisté.
     * Chargé manuellement depuis FactureRepository.
     */
    private List<FactureDto> factures = new ArrayList<>();
}