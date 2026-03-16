package com.github.limaaa00.hamburgueria_api1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class Hamburgueria2Controller {

    @GetMapping("/comboEspecial")
    public String combo1(){
        return "Refrigerante 500ml +" +
                " X-Bacon 2 carnes 180g + " +
                " Batata Frita G +" +
                " Milkshake de morango -- R$89,90";
    }
}
