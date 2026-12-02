package br.com.etechoracio.descartesustentavel.entity;

import jakarta.validation.constraints.*;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "TBL_DESCARTE_ELETRONICO", schema = "dbo")
public class DescarteEletronico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_DESCARTE")
    private Long id;

    @NotBlank
    @Column(name = "TX_MATRICULA_ALUNO")
    private String matriculaAluno;

    @NotBlank
    @Column(name = "TX_TIPO_ITEM")
    private String tipoItem;

    @NotNull
    @Min(1)
    @Max(100000)
    @Column(name = "NR_PESO_GRAMAS")
    private Double pesoGramas;

    @Column(name = "NR_PONTOS_GERADOS")
    private Integer pontosGerados;

    @Column(name = "CHK_VALIDADO")
    private Boolean validado;
}