package com.jetbrains.learn.productservicemarbatch.dtos;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductNotFoundExceptionDTO{
   private String message;
   private String resolution;
}
