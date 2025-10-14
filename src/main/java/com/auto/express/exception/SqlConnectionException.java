package com.auto.express.exception;

public class SqlConnectionException extends RuntimeException {
    public SqlConnectionException(String mensaje){
        super(mensaje);
    }

}
