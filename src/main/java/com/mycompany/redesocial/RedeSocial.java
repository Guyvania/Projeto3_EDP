/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.redesocial;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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
    
    public class GrafoRedeSocial implements Serializable {
        private Map<Pessoa, List<Pessoa>> amizades;
    
        public GrafoRedeSocial() {
            amizades = new HashMap<>();
        }
    
        public void addPerson(Pessoa p) {
            if (!amizades.containsKey(p)) {
                amizades.put(p, new ArrayList<>());
                System.out.println(p.getNome() + " adicionado/a à rede! social");
            }
        }
    
        public void addAmigos(Pessoa p1, Pessoa p2) {
            if (!amizades.containsKey(p1)) addPerson(p1);
            if (!amizades.containsKey(p2)) addPerson(p2);
        
            amizades.get(p1).add(p2);
            amizades.get(p2).add(p1);
            System.out.println(p1.getNome() + " e " + p2.getNome() + " agora são amigos!");
        }
    
        public void listarmigos(Pessoa p) {
            if (amizades.containsKey(p)) {
                System.out.print("Amigos de " + p.getNome() + ": ");
                List<Pessoa> friends = amizades.get(p);
                if (friends.isEmpty()) {
                    System.out.println("Nenhum amigo ainda");
                } else {
                    for (Pessoa amigo : friends) {
                        System.out.print(amigo.getNome() + " | ");
                    }
                    System.out.println();
                }
            }
        }   
    
        public void mostrarRede() {
            System.out.println("\n=== REDE SOCIAL ===");
            for (Pessoa p : amizades.keySet()) {
                System.out.print(p.getNome() + " está conectado com: ");
                for (Pessoa friend : amizades.get(p)) {
                    System.out.print(friend.getNome() + " ");
                }
                System.out.println();
            }
        }
    
        public void salvarFicheiro(String filename) throws IOException {
            FileOutputStream fos = new FileOutputStream(filename);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(this);
            oos.close();
            fos.close();
            System.out.println("\n Rede salva em: " + filename);
        }
    
        public static GrafoRedeSocial recarregarFicheiro(String filename) throws IOException, ClassNotFoundException {
            FileInputStream fis = new FileInputStream(filename);
            ObjectInputStream ois = new ObjectInputStream(fis);
            GrafoRedeSocial graph = (GrafoRedeSocial) ois.readObject();
            ois.close();
            fis.close();
            System.out.println("\n Rede carregada de: " + filename);
            return graph;
        }
    }
}  
