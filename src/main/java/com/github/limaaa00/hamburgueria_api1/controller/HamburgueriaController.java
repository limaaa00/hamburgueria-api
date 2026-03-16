package com.github.limaaa00.hamburgueria_api1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class HamburgueriaController {

@GetMapping("/combo1")
   public String combo1(){
    return "Batata Frita G + " +
            " CheeseBurguer M -- R$39,90";
}
@GetMapping("/combo/kids")
    public String combo2(){
        return "Batata Frita P +" +
                " CheeseBurguer P -- R$27,60";
    }



}
