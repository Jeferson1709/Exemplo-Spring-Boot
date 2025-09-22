package br.senac.sp.tads.dsw.exemplo_spring_mvc.model;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@NoArgsConstructor
@AllArgsConstructor
@Data
public class Pessoa {
    @NotBlank(message = "Nome é obrigatório!")
    private String nome;

    @NotBlank(message = "Nome é obrigatório!")
    private String sobrenome;


}
