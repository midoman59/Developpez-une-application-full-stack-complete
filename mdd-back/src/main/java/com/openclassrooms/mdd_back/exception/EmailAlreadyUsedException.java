package com.openclassrooms.mdd_back.exception;

/**
 * Exception levée quand un email est déjà utilisé lors de l'inscription
 */
public class EmailAlreadyUsedException extends RuntimeException {
    public EmailAlreadyUsedException(String message) {
        super(message);
    }
}
