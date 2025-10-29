/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Classes;

/**
 *
 * @author User
 */
public class Cliente {
    
    protected String Nome;
    protected String Endereco;
    protected int Telefone;
    
    public Cliente(String Nome, String Endereco, int Telefone){
        
        this.Nome = Nome;
        this.Endereco = Endereco;
        this.Telefone = Telefone;
        
        
    }
    
    //getting Nome
    public String getNome(){
        return this.Nome;
    }
    
    //getting Endereco
    public String getEndereco(){
        return this.Endereco;
    }
    
    //getting Telefone
    public int getTelefone(){
        return this.Telefone;
    }
    
    public void mostrarCliente(){
        System.out.println("Nome: "+ Nome);
        System.out.println("Endereco: "+ Endereco);
        System.out.println("Telefone: "+ Telefone);
    }
    
}
