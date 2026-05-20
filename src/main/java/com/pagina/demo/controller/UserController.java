/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pagina.demo.controller;


import com.pagina.demo.model.UserBean;
import com.pagina.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 *
 * @author Aluno
 */
@Controller
public class UserController {
 
    @Autowired
    private UserService userService;
 
    @GetMapping("/cadastro")
    public String exibirCadastro(Model model) {
        model.addAttribute("user", new UserBean());
        return "Cadastro";
    }
 
     @PostMapping("/registrar")
    public String registrar(@RequestBody UserBean user) {
        userService.registrar(user);
        return "Cadastro feito com sucesso";
    }
}
