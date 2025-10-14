package com.auto.express.exception;

public class SupplierException extends RuntimeException{
    public SupplierException(String mensaje){
        super(mensaje);
    }
    public SupplierException(String message, Throwable cause) {
        super(message, cause);
    }
}
