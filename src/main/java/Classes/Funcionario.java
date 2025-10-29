/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Classes;

/**
 *
 * @author User
 */
public class Funcionario {
    private String NomeF;
    private String Cpf;
    private String Funcao;
    private double  Salario;
    
    
  public   Funcionario(String NomeF, String Cpf, String Funcao, double  Salario){
      this.NomeF = NomeF;
      this.Cpf = Cpf;
      this.Funcao = Funcao;
      this.Salario = Salario;
      
  }
    
    //getting NomeF
  public String getNome(){
      return this.NomeF;
  }
    //getting Cpf
  public String getCpf(){
      return this.Cpf;
  } 
   //getting Funcao
  public String getFuncao(){
      return this.Funcao;
  }  
    //getting Salario
  public double getSalario(){
      return this.Salario;
  } 
  
      public void mostrarFuncionario(){
        System.out.println("Nome: "+ NomeF);
        System.out.println("Cpf: "+ Cpf);
        System.out.println("Funcao: "+ Funcao);
        System.out.println("Salario:R$ "+ Salario);
    }
 
}
