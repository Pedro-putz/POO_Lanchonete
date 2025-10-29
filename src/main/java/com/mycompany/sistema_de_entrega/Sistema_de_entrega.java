/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sistema_de_entrega;

import java.util.ArrayList;
import java.util.Scanner;
import Classes.Cliente;
import Classes.Pedido;
import Classes.Funcionario;
/**
 *
 * @author User
 */
public class Sistema_de_entrega {
 
    private static final ArrayList<Cliente> clientes = new ArrayList<>();
    private static final ArrayList<Pedido> pedidos = new ArrayList<>();
    private static final ArrayList<Funcionario> funcionarios = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        int opcao;
        
        do {
            System.out.println("\n=== SISTEMA LANCHONETE ===");
            System.out.println("1 - Adicionar Cliente");
            System.out.println("2 - Fazer Pedido");
            System.out.println("3 - Adicionar Funcionario");
            System.out.println("4 - Ver Todos os Clientes");
            System.out.println("5 - Ver Todos os Pedidos");
            System.out.println("6 - Ver Todos os Funcionarios");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opcao: ");
            
            opcao = scanner.nextInt();
            scanner.nextLine();
            
            switch(opcao) {
                case 1 -> adicionarCliente();
                case 2 -> fazerPedido();
                case 3 -> adicionarFuncionario();
                case 4 -> verClientes();
                case 5 -> verPedidos();
                case 6 -> verFuncionarios();
                case 0 -> System.out.println("Saindo do sistema...");
                default -> System.out.println("Opcao invalida!");
            }
        } while(opcao != 0);
    }
    
    private static void adicionarCliente() {
        System.out.println("\n--- ADICIONAR CLIENTE ---");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        
        System.out.print("Endereco: ");
        String endereco = scanner.nextLine();
        
        System.out.print("Telefone (apenas numeros): ");
        int telefone = scanner.nextInt();
        scanner.nextLine(); // Limpar buffer
        
        Cliente cliente = new Cliente(nome, endereco, telefone);
        clientes.add(cliente);
        
        System.out.println("Cliente adicionado com sucesso!");
    }
    
    private static void fazerPedido() {
        if (clientes.isEmpty()) {
            System.out.println("Nao ha clientes cadastrados! Cadastre um cliente primeiro.");
            return;
        }
        
        System.out.println("\n--- FAZER PEDIDO ---");
        
        // Mostrar clientes disponíveis
        System.out.println("Clientes cadastrados:");
        for (int i = 0; i < clientes.size(); i++) {
            System.out.println((i + 1) + " - " + clientes.get(i).getNome());
        }
        
        System.out.print("Escolha o numero do cliente: ");
        int escolhaCliente = scanner.nextInt();
        scanner.nextLine(); // Limpar buffer
        
        if (escolhaCliente < 1 || escolhaCliente > clientes.size()) {
            System.out.println("Cliente invalido!");
            return;
        }
        
        Cliente clienteEscolhido = clientes.get(escolhaCliente - 1);
        
        System.out.print("Comida: ");
        String comida = scanner.nextLine();
        
        System.out.print("Forma de pagamento (PIX/CARTAO): ");
        String formaPagamento = scanner.nextLine();
        
        // Criar pedido usando os dados do cliente escolhido
        Pedido pedido = new Pedido(
            clienteEscolhido.getNome(),
            clienteEscolhido.getEndereco(),
            clienteEscolhido.getTelefone(),
            comida,
            formaPagamento
        );
        
        pedidos.add(pedido);
        System.out.println("Pedido realizado com sucesso!");
    }
    
    private static void adicionarFuncionario() {
        System.out.println("\n--- ADICIONAR FUNCIONARIO ---");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        
        System.out.print("CPF: ");
        String cpf = scanner.nextLine();
        
        System.out.print("Funcao: ");
        String funcao = scanner.nextLine();
        
        System.out.print("Salario: ");
        double salario = scanner.nextDouble();
        scanner.nextLine(); // Limpar buffer
        
        Funcionario funcionario = new Funcionario(nome, cpf, funcao, salario);
        funcionarios.add(funcionario);
        
        System.out.println("Funcionario adicionado com sucesso!");
    }
    
    private static void verClientes() {
        System.out.println("\n--- TODOS OS CLIENTES ---");
        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
        } else {
            for (int i = 0; i < clientes.size(); i++) {
                System.out.println("\nCliente " + (i + 1) + ":");
                clientes.get(i).mostrarCliente();
            }
        }
    }
    
    private static void verPedidos() {
        System.out.println("\n--- TODOS OS PEDIDOS ---");
        if (pedidos.isEmpty()) {
            System.out.println("Nenhum pedido realizado.");
        } else {
            for (int i = 0; i < pedidos.size(); i++) {
                System.out.println("\nPedido " + (i + 1) + ":");
                pedidos.get(i).mostrarPedido();
            }
        }
    }
    
    private static void verFuncionarios() {
        System.out.println("\n--- TODOS OS FUNCIONARIOS ---");
        if (funcionarios.isEmpty()) {
            System.out.println("Nenhum funcionario cadastrado.");
        } else {
            for (int i = 0; i < funcionarios.size(); i++) {
                System.out.println("\nFuncionario " + (i + 1) + ":");
                funcionarios.get(i).mostrarFuncionario();
            }
        }
    }
}
