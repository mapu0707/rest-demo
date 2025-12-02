package com.devsenior.rest.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/api/hello")
public class HelloController {

    @GetMapping
    public String sayHelloWorld(){
        return "Hello World";
    }
    @GetMapping("/name")
    public String sayHelloToMe(
            @RequestParam("nombre") String name, 
            @RequestParam(value="apellido", required = false, defaultValue = "Smith") String lastname){
        return String.format("Hello %s %s!", name, lastname);
    }

    @GetMapping("/name2/{name}")
    public Map<String, Object> sayHelloToMe2(@PathVariable("name") String name){
        var value = String .format("Hello %s again!", name);
        return Map.of("nombre", value, "edad", 1, "activo", true);
    }
    @PostMapping
    public String postMethodName(@RequestBody String entity){
        return "Creando la entidad: " +entity;
    }

    @PutMapping
    public String putMethodName(@RequestBody String entity){
        return "Actualizando la entidad: " +entity;
    }

    @DeleteMapping("/{id}")
    public String deleteMethodName(@PathVariable String id){
        return "Eliminando el Id: "+id;
    }
}
