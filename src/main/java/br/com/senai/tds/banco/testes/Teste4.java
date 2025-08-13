/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.senai.tds.banco.testes;

import br.com.senai.tds.banco.model.Pessoa;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author jeison
 */
public class Teste4 {
    
    public static void main(String[] args) {
        
        int continuar = 0;

        List<Pessoa> pessoas = new ArrayList<>();

        while(continuar != 1){
            
            JOptionPane.showMessageDialog(null, "Informe os dados a seguir para cadastrar uma pessoa no banco.");
            
            Pessoa pessoa = new Pessoa();

            pessoa.setNome(JOptionPane.showInputDialog("Informe o nome: "));

            pessoa.setSobrenome(JOptionPane.showInputDialog("Informe o sobrenome: "));

            pessoa.setEndereco(JOptionPane.showInputDialog("Informe o endereço: "));

            pessoa.setBairro(JOptionPane.showInputDialog("Informe o bairro: "));

            pessoa.setCidade(JOptionPane.showInputDialog("Informe a cidade: "));

            pessoa.setUf(JOptionPane.showInputDialog("Informe o estado com dois digitos: "));

            pessoa.setEmail(JOptionPane.showInputDialog("Informe o e-mail: "));

            pessoa.setContato(JOptionPane.showInputDialog("Informe o contato: "));

            pessoa.setCpf(JOptionPane.showInputDialog("Informe o CPF: "));

            pessoa.setDataDeNascimento(JOptionPane.showInputDialog("Informe a data de nascimento: "));

            pessoas.add(pessoa);
            
            continuar = JOptionPane.showConfirmDialog(null, "Gostaria de cadastrar mais uma pessoa:", "Continuar", JOptionPane.YES_NO_OPTION);
        }

        for(Pessoa pessoa : pessoas) {
            System.out.println("\n" + pessoa.toString());
//            JOptionPane.showMessageDialog(null, pessoa.toString()) ;
        }
    }
}
