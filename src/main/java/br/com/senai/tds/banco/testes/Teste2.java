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
public class Teste2 {
    
    public static void main(String[] args) {
        
        Scanner qtdPessoas = new Scanner(System.in);
        
        System.out.println("Informe a quantidade de pessoas a serem cadastradas: ");
        int tamVetor = qtdPessoas.nextInt();
        Pessoa[] pessoas = new Pessoa[tamVetor];
        
        for(int i = 0; i < tamVetor; i++) {
            Scanner entrada = new Scanner(System.in);
        
            Pessoa pessoa = new Pessoa();

            System.out.println("Digite o seu nome: ");
            pessoa.setNome(entrada.next());

            System.out.println("Digite o seu sobrenome: ");
            pessoa.setSobrenome(entrada.next());

            System.out.println("Digite o seu endereço: ");
            pessoa.setEndereco(entrada.next());

            System.out.println("Digite o seu bairro: ");
            pessoa.setBairro(entrada.next());

            System.out.println("Digite a sua cidade: ");
            pessoa.setCidade(entrada.next());

            System.out.println("Digite o seu estado com dois digitos: ");
            pessoa.setUf(entrada.next());

            System.out.println("Digite o seu e-mail: ");
            pessoa.setEmail(entrada.next());

            System.out.println("Digite o seu contato: ");
            pessoa.setContato(entrada.next());

            System.out.println("Digite o seu CPF: ");
            pessoa.setCpf(entrada.next());

            System.out.println("Digite a sua data de nascimento: ");
            pessoa.setDataDeNascimento(entrada.next());
            pessoas[i] = pessoa;
        }
        
        for(int i = 0; i < tamVetor; i++) {
            System.out.println("\n" + pessoas[i].toString());
        }
    }
    
}
