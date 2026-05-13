package com.abbtech.exception2;

import java.io.Serial;

public class ProductException extends RuntimeException{
    @Serial
    private static final long serialVersionUID = 1324567L;

    private String message;

    public ProductException(ProductErrorEnum message){
        super(String.valueOf((message)));
        this.message = String.valueOf(message);
    }

    public String getMessage(){
        return message;

    }
}
