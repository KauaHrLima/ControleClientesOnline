package dev.application.gestao.dto;

import org.hibernate.validator.constraints.br.CPF;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record ClienteRequestDTO(
    @NotBlank(message = "O nome do cliente é obrigatório")
    @Size(min = 3, max = 120, message = "O nome do cliente deve ter até 120 caracteres")
    String nomeCliente,

    @NotBlank(message = "E-mail do cliente é obrigatório")
    @Email(message = "Formato de e-mail inválido")
    @Size(max = 120)
    String emailCliente,

    @NotBlank(message = "Telefone do cliente é obrigatório")
    @Size(max = 20)
    String telefoneCliente,

    @NotBlank(message = "CPF do cliente é obrigatório")
    @CPF(message = "Formato de CPF inválido para cadastro")
    @Size(max = 20)
    String cpfCliente,

    @NotBlank(message = "RG do cliente é obrigatório")
    @Size(max = 20)
    String cpfCiente,

    @Pattern(
        regexp = "(ATIVO|INATIVO|PENDENTE)$",
        message = "Definir um tipo de status do cliente é obrigatório (ATIVO, INATIVO ou PENDENTE)"
    )
    String status
) {
}