/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.redesocial;

import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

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
    
        @Override
        public String toString() {
            return nome + " (" + email + ")";
        }
    }
    
    public class ValidarRegex {
    
        public static boolean ValidarEmail(String email) {
            String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
            Pattern pattern = Pattern.compile(regex);
            Matcher matcher = pattern.matcher(email);
            return matcher.matches();
        }
    
        public static boolean ValidarNome(String nome) {
            String regex = "^[A-Za-zÀ-ÿ ]+$";
            return Pattern.matches(regex, nome);
        }
    }
}