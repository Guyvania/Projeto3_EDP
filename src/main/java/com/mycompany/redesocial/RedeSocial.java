/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.redesocial;

import java.io.Serializable;

/**
 *
 * @author Guyvânia Rosa
 */
public class RedeSocial {

    public static void main(String[] args) {
        System.out.println("Hello World!");
    }
    
    public class Pessoa implements Serializable {
        private String nome;
        private String email;
    
        public Pessoa(String nome, String email) {
            this.nome = nome;
            this.email = email;
        }
        
        public String getNome() { 
            return nome; 
        }
        public String getEmail() {
            return email;
        }
    
        public String toString() {
            return nome + " (" + email + ")";
        }
    }
}