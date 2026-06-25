package org.formation.projet5.models;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table("facture")
public class FactureDto {

    @Id
    private Integer id;

    @Column("id_client")
    private Integer idClient;

    @NotBlank
    private String libelle;

    private Double montant;
}