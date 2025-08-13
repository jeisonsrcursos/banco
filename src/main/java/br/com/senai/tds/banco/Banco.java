/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package br.com.senai.tds.banco;

import br.com.senai.tds.banco.model.Pessoa;
import java.time.LocalDateTime;

/**
 *
 * @author jeison
 */
public class Banco {

    public static void main(String[] args) {
        
        Pessoa p1 = new Pessoa();
        
        p1.setNome("Fulano");
        p1.setSobrenome("de Tal");
        p1.setEndereco("Rua A");
        p1.setBairro("Centro");
        p1.setCidade("São Gonçalo");
        p1.setUf("RJ");
        p1.setEmail("fulano@email.lan");
        p1.setContato("12345678");
        p1.setCpf("123-456-789-01");
        p1.setDataDeNascimento("13/05/1996");
        //p1.setDataCadastro(LocalDateTime.now());
        
        Pessoa p2 = new Pessoa();
        p2.setNome("Beltrano");
        p2.setSobrenome("da Silva");
        
        System.out.println(p1.toString());
        System.out.println("\n" + p2.toString());
    }
}
