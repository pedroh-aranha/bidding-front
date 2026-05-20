/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pagina.demo.repository;

import com.pagina.demo.model.UserBean;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author Aluno
 */
@org.springframework.stereotype.Repository
public class UserRepository {
    
 
    /* Verifica se e-mail já existe no banco */
    public boolean emailExiste(String email) {
        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(
                "SELECT id FROM usuarios WHERE email = ?"
            );
            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
 
    /* Insere novo usuário */
    public void registrar(UserBean user) {
        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(
                "INSERT INTO usuarios (nome, email, senha, role) VALUES (?, ?, ?, ?)"
            );
            stmt.setString(1, user.getNome());
            stmt.setString(2, user.getEmail());
            stmt.setString(3, user.getSenha());
            stmt.setString(4, user.getRole());
 
            int linhas = stmt.executeUpdate();
            if (linhas == 0) {
                throw new SQLException("Nenhuma linha foi inserida.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
 
    
}
