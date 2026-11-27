package dev.application.gestao.exception;

public class CpfClienteNaoEncontradoException extends RuntimeException {
    public CpfClienteNaoEncontradoException(String cpfCliente) {
        super("CPF do cliente nao pode ser encontrado: " + cpfCliente);
    }
}