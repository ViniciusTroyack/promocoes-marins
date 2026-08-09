package br.com.promohunter.whatsapp.infrastructure;

public class PublicationUnavailableException extends RuntimeException {
    public PublicationUnavailableException(String message, Throwable cause) {
        super(message, cause);
    }
}
