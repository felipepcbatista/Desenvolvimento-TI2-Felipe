// Tratamento global de exceções para a API
package com.duzepesqueiro.application.exception;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String msg) { super(msg); }
}

