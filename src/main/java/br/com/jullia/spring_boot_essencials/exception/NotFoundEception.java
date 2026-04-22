package br.com.jullia.spring_boot_essencials.exception;

public class NotFoundEception extends RuntimeException{
    public NotFoundEception(String message) {
        super(message);
    }

}
