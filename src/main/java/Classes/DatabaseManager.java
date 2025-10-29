/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Classes;

import java.sql.*;

public class DatabaseManager {
    
    // Salvar Cliente no MySQL
    public static void salvarCliente(Cliente cliente) {
        String sql = "INSERT INTO cliente (nome, endereco, telefone) VALUES (?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, cliente.getNome());
            stmt.setString(2, cliente.getEndereco());
            stmt.setString(3, "9" + cliente.getTelefone());
            
            stmt.executeUpdate();
            System.out.println("Cliente salvo no banco de dados!");
            
        } catch (SQLException e) {
            System.out.println("Erro ao salvar cliente: " + e.getMessage());
        }
    }
    
    // Salvar Funcionario no MySQL
    public static void salvarFuncionario(Funcionario funcionario) {
        String sql = "INSERT INTO funcionario (nome, cpf, funcao, salario) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, funcionario.getNome());
            stmt.setString(2, funcionario.getCpf());
            stmt.setString(3, funcionario.getFuncao());
            stmt.setDouble(4, funcionario.getSalario());
            
            stmt.executeUpdate();
            System.out.println("Funcionario salvo no banco de dados!");
            
        } catch (SQLException e) {
            System.out.println("Erro ao salvar funcionario: " + e.getMessage());
        }
    }
    
    // Salvar Pedido no MySQL
    public static void salvarPedido(Pedido pedido) {
        String sql = "INSERT INTO pedido (nome_cliente, endereco_cliente, telefone_cliente, comida, forma_pagamento) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, pedido.getNome());
            stmt.setString(2, pedido.getEndereco());
            stmt.setString(3, "9" + pedido.getTelefone());
            stmt.setString(4, pedido.getComida());
            stmt.setString(5, pedido.getFormaPagamento());
            
            stmt.executeUpdate();
            System.out.println("Pedido salvo no banco de dados!");
            
        } catch (SQLException e) {
            System.out.println("Erro ao salvar pedido: " + e.getMessage());
        }
    }
}