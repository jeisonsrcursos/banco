/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.senai.tds.banco.testes;

import br.com.senai.tds.banco.model.Pessoa;
import java.util.Scanner;

/**
 *
 * @author jeison
 */
public class Teste1 {
    
    public static void main(String[] args) {
        
        Scanner entrada = new Scanner(System.in);
        
        Pessoa p1 = new Pessoa();
        
        System.out.println("Digite o seu nome: ");
        p1.setNome(entrada.next());
        
        System.out.println("Digite o seu sobrenome: ");
        p1.setSobrenome(entrada.next());
        
        System.out.println("Digite o seu endereço: ");
        p1.setEndereco(entrada.next());
        
        System.out.println("Digite o seu bairro: ");
        p1.setBairro(entrada.next());
        
        System.out.println("Digite a sua cidade: ");
        p1.setCidade(entrada.next());
        
        System.out.println("Digite o seu estado com dois digitos: ");
        p1.setUf(entrada.next());
        
        System.out.println("Digite o seu e-mail: ");
        p1.setEmail(entrada.next());
        
        System.out.println("Digite o seu contato: ");
        p1.setContato(entrada.next());
        
        System.out.println("Digite o seu CPF: ");
        p1.setCpf(entrada.next());
        
        System.out.println("Digite a sua data de nascimento: ");
        p1.setDataDeNascimento(entrada.next());
        
        System.out.println("\n" + p1.toString());
    }
    
}
