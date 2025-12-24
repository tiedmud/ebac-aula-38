package br.com.ebac.ebac_modulo_54.exception;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(String mensagem) {
        super(mensagem);
    }
}