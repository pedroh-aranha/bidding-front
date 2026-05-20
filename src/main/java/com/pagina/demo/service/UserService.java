/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pagina.demo.service;

import com.pagina.demo.model.UserBean;
import com.pagina.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

/**
 *
 * @author Aluno
 */
@Service
public class UserService {
 
    @Autowired
    private UserRepository repository;
 
    public void registrar(UserBean user) {
 
        // Validações
        if (user.getNome() == null || user.getNome().isBlank()) {
            throw new ResponseStatusException(HttpStatusCode.valueOf(400), "Nome não preenchido.");
        }
        if (user.getEmail() == null || user.getEmail().isBlank()) {
            throw new ResponseStatusException(HttpStatusCode.valueOf(400), "E-mail não preenchido.");
        }
        if (user.getSenha() == null || user.getSenha().isBlank()) {
            throw new ResponseStatusException(HttpStatusCode.valueOf(400), "Senha não preenchida.");
        }
        if (user.getSenha().length() < 6) {
            throw new ResponseStatusException(HttpStatusCode.valueOf(400), "A senha deve ter no mínimo 6 caracteres.");
        }
        if (repository.emailExiste(user.getEmail())) {
            throw new ResponseStatusException(HttpStatusCode.valueOf(400), "E-mail já cadastrado.");
        }
 
        // Role padrão
        if (user.getRole() == null || user.getRole().isBlank()) {
            user.setRole("Fornecedor");
        }
 
        repository.registrar(user);
    }
 

}