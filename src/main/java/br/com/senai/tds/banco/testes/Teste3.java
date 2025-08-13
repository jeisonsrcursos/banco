/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.senai.tds.banco.testes;

import br.com.senai.tds.banco.model.Pessoa;
import javax.swing.JOptionPane;

/**
 *
 * @author jeison
 */
public class Teste3 {
    
    public static void main(String[] args) {
        
        String qtdPessoas = JOptionPane.showInputDialog("Informe a quantidade de pessoas: ");
        
        int tamVetor = Integer.parseInt(qtdPessoas);
        
        Pessoa[] pessoas = new Pessoa[tamVetor];
        
        for(int i = 0; i < tamVetor; i++) {
        
            Pessoa pessoa = new Pessoa();
            
            pessoa.setNome(JOptionPane.showInputDialog("Informe o nome: "));
            
            pessoa.setSobrenome(JOptionPane.showInputDialog("Informe o sobrenome: "));
            
            pessoa.setEndereco(JOptionPane.showInputDialog("Informe o endereço: "));
            
            pessoa.setBairro(JOptionPane.showInputDialog("Informe o bairro: "));
            
            pessoa.setCidade(JOptionPane.showInputDialog("Informe a: "));
            
            pessoa.setUf(JOptionPane.showInputDialog("Informe o estado com dois digitos: "));
            
            pessoa.setEmail(JOptionPane.showInputDialog("Informe o e-mail: "));
            
            pessoa.setContato(JOptionPane.showInputDialog("Informe o contato: "));
            
            pessoa.setCpf(JOptionPane.showInputDialog("Informe o CPF: "));
            
            pessoa.setDataDeNascimento(JOptionPane.showInputDialog("Informe a data de nascimento: "));
            
            pessoas[i] = pessoa;
        }
        
        for(int i = 0; i < tamVetor; i++) {
            System.out.println("\n" + pessoas[i].toString());
        }
    }
    
}
