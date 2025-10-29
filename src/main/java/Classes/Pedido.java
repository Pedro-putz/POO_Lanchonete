/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Classes;

/**
 *
 * @author User
 */
public class Pedido extends Cliente {
     
    private  String Comida;
    private String formaPagamento; 
    
    
    
    public Pedido(String Nome,String Endereco,int Telefone, String Comida, String formaPagamento){
      
        super(Nome,Endereco,Telefone);
        this.Comida = Comida;
        setFormaPagamento(formaPagamento);
        
    }
    
    //getting Comida
    public String getComida(){
        return this.Comida;
    }
    // getting formaPagamento
    public String getFormaPagamento() {
        return formaPagamento;
    }
    
    //Funcao para a formaPagamento
      public void setFormaPagamento(String formaPagamento) {
        if (formaPagamento.equals("PIX") || formaPagamento.equals("CARTAO")) {
            this.formaPagamento = formaPagamento;
        } else {
            System.out.println("Forma de pagamento inválida! Use PIX ou CARTAO.");
            this.formaPagamento = "PIX";
        }
    }
    
        public void mostrarPedido(){
        System.out.println("Nome: "+ Nome);
        System.out.println("Endereco: "+ Endereco);
        System.out.println("Telefone: "+ Telefone);
        System.out.println("Comida: "+ Comida);
        System.out.println("Forma de pagamento: "+ formaPagamento);
    }
}
