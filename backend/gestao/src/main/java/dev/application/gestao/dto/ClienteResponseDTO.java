package dev.application.gestao.dto;

import java.time.LocalDateTime;

import dev.application.gestao.model.Clientes;

public record ClienteResponseDTO(
    Integer id,
    String nomeCliente,
    String emailCliente,
    String telefoneCliente,
    String cpfCliente,
    String rgCliente,
    String status,
    LocalDateTime cadastradoEm,
    LocalDateTime atualizadoEm
) {

    public static ClienteResponseDTO fromEntity(Clientes c) {
        return new ClienteResponseDTO(
            c.getId(),
            c.getNomeCliente(),
            c.getEmailCliente(),
            c.getTelefoneCliente(),
            c.getCpfCliente(),
            c.getRgCliente(),
            c.getStatus(),
            c.getCadastradoEm(),
            c.getAtualizadoEm()
        );
    }
}