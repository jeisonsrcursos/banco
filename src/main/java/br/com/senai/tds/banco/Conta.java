/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.senai.tds.banco;

import br.com.senai.tds.banco.model.Pessoa;

/**
 *
 * @author jeison
 */
public class Conta {
    
    private String agencia;
    private String numeroConta;
    private float saldo;

    /**
     * @return the agencia
     */
    public String getAgencia() {
        return agencia;
    }

    /**
     * @param agencia the agencia to set
     */
    public void setAgencia(String agencia) {
        this.agencia = agencia;
    }

    /**
     * @return the numeroConta
     */
    public String getNumeroConta() {
        return numeroConta;
    }

    /**
     * @param numeroConta the numeroConta to set
     */
    public void setNumeroConta(String numeroConta) {
        this.numeroConta = numeroConta;
    }

    /**
     * @return the saldo
     */
    public float getSaldo() {
        return saldo;
    }

    /**
     * @param saldo the saldo to set
     */
    public boolean depositar(float saldo) {
        if(saldo <= 0) {
            return false;
        }
        this.saldo += saldo;
        return true;
    }
    
    public boolean sacar(float valor) {
        if(saldo > this.saldo) {
            return false;
        }
        this.saldo += saldo;
        return true;
    }
    
}
