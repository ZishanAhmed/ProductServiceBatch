package com.jetbrains.learn.productservicemarbatch.exceptionhandler;

import com.jetbrains.learn.productservicemarbatch.dtos.ExceptionDTO;
import com.jetbrains.learn.productservicemarbatch.dtos.ProductNotFoundExceptionDTO;
import com.jetbrains.learn.productservicemarbatch.exceptions.ProductNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ArithmeticException.class)
    public ResponseEntity<ExceptionDTO> handleArithmeticException(){
        ExceptionDTO exceptionDTO = new ExceptionDTO();
        exceptionDTO.setMessage("Something went wrong...!");
        exceptionDTO.setResolution("Nothing can be done...!");

        ResponseEntity<ExceptionDTO> responseEntity =
                new ResponseEntity<>(exceptionDTO, HttpStatus.INTERNAL_SERVER_ERROR);
        return responseEntity;
    }

    @ExceptionHandler(ArrayIndexOutOfBoundsException.class)
    public ResponseEntity<ExceptionDTO> handleArrayIndexOutOfBoundException(){
        ResponseEntity<ExceptionDTO> responseEntity =
                new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        return responseEntity;
    }

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<ProductNotFoundExceptionDTO> handleProductNotFoundException(ProductNotFoundException ex){
        ProductNotFoundExceptionDTO productNotFoundExceptionDTO = new ProductNotFoundExceptionDTO();
        productNotFoundExceptionDTO.setMessage("Product with the id "+ ex.getId() +" not found");

        return new ResponseEntity<>(productNotFoundExceptionDTO, HttpStatus.NOT_FOUND);
    }
}
