package dev.application.gestao.exception;

public class EmailNaoEncontradoException extends RuntimeException {
    public EmailNaoEncontradoException(String emailCliente) {
        super("E-mail do cliente nao pode ser encontrado: " + emailCliente);
    }
}