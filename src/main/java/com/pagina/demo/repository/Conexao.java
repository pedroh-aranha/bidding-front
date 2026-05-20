/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pagina.demo.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Aluno
 */
public class Conexao {
 
    public static final String URL   = "jdbc:mysql://localhost:3307/db_bidding_system";
    public static final String USER  = "root";
    public static final String SENHA = "";
    private static Connection conn = null;
 
    private Conexao() {}
 
    public static synchronized Connection conectar() {
        try {
            if (conn == null || conn.isClosed()) {
                conn = DriverManager.getConnection(URL, USER, SENHA);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return conn;
    }
}