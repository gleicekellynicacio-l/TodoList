package br.com.taskmanager.exceptions;

public class OpcaoInvalidaException extends Exception {
    public OpcaoInvalidaException(String mensagem) {
        super(mensagem);
    }
}