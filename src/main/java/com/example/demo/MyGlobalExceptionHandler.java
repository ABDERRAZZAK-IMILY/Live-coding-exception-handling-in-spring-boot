
package com.example.demo;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
class MyGlobalExceptionHandler {


    @ExceptionHandler(IllegalArgumentException.class)

    public ResponseEntity<Object>  Handeller(IllegalArgumentException ex){

    Map<String , String> errorresponse = Map.of(
        "Typer error :" , "Invalide input"
        , "message " , ex.getMessage()
    );

    return new ResponseEntity<>(errorresponse , HttpStatus.BAD_REQUEST);


    }

}