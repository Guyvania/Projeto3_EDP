package com.mycompany.redesocial;

import java.io.*;
import java.util.*;
import java.util.regex.*;

/**
 *
 * @author Guyvânia Rosa
 */
public class RedeSocial {

    public static void main(String[] args) {Scanner scanner = new Scanner(System.in);
        GrafoRedeSocial rede = new GrafoRedeSocial();

        System.out.println("=== SISTEMA DA REDE SOCIAL ===");

        Pessoa ana = criarPessoaComValidacao(scanner, "Ana");
        Pessoa joao = criarPessoaComValidacao(scanner, "João");
        Pessoa maria = criarPessoaComValidacao(scanner, "Maria");
        Pessoa pedro = criarPessoaComValidacao(scanner, "Pedro");

        rede.addPessoa(ana);
        rede.addPessoa(joao);
        rede.addPessoa(maria);
        rede.addPessoa(pedro);

        System.out.println("\n-- AMIZADES --");
        rede.addAmigos(ana, joao);
        rede.addAmigos(ana, maria);
        rede.addAmigos(joao, pedro);
        rede.addAmigos(maria, pedro);

        rede.mostrarRede();

        System.out.println("\n-- LISTA DE AMIGOS --");
        rede.listarAmigos(ana);
        rede.listarAmigos(pedro);

        try {
            rede.salvarFicheiro("rede_social.estga");
            GrafoRedeSocial carregada = GrafoRedeSocial.recarregarFicheiro("rede_social.estga");
            carregada.mostrarRede();
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }

        scanner.close();
    }

    private static Pessoa criarPessoaComValidacao(Scanner scanner, String nomePadrao) {
        String nome;
        String email;

        do {
            System.out.print("Nome para " + nomePadrao + ": ");
            nome = scanner.nextLine();
        } while (!ValidarRegex.validarNome(nome));

        do {
            System.out.print("Email para " + nome + ": ");
            email = scanner.nextLine();
        } while (!ValidarRegex.validarEmail(email));

        return new Pessoa(nome, email);
    }
}

/*« CLASSE PESSOA */
class Pessoa implements Serializable {

    private static final long serialVersionUID = 1L;

    private String nome;
    private String email;

    public Pessoa(String nome, String email) {
        this.nome = nome;
        this.email = email;
    }

    public String getNome() { return nome; }
    public String getEmail() { return email; }

    @Override
    public String toString() {
        return nome + " (" + email + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Pessoa)) return false;
        Pessoa p = (Pessoa) o;
        return email.equals(p.email);
    }

    @Override
    public int hashCode() {
        return email.hashCode();
    }
}

/*  VALIDAÇÃO COM REGEX  */
class ValidarRegex {

    public static boolean validarEmail(String email) {
        String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        return Pattern.matches(regex, email);
    }

    public static boolean validarNome(String nome) {
        String regex = "^[A-Za-zÀ-ÿ ]+$";
        return Pattern.matches(regex, nome);
    }
}

/*  GRAFO DA REDE SOCIAL  */
class GrafoRedeSocial implements Serializable {

    private static final long serialVersionUID = 1L;

    private Map<Pessoa, List<Pessoa>> amizades = new HashMap<>();

    public void addPessoa(Pessoa p) {
        amizades.putIfAbsent(p, new ArrayList<>());
        System.out.println(p.getNome() + " adicionado à rede social!");
    }

    public void addAmigos(Pessoa p1, Pessoa p2) {
        addPessoa(p1);
        addPessoa(p2);

        if (!amizades.get(p1).contains(p2)){
            amizades.get(p1).add(p2);
        }
        if (!amizades.get(p2).contains(p1)){
            amizades.get(p2).add(p1);
        }
        System.out.println(p1.getNome() + " e " + p2.getNome() + " agora são amigos!");
    }

    public void listarAmigos(Pessoa p) {
        System.out.print("Amigos de " + p.getNome() + ": ");
        List<Pessoa> amigos = amizades.get(p);

        if (amigos == null || amigos.isEmpty()) {
            System.out.println("Nenhum amigo.");
            return;
        }

        amigos.forEach(a -> System.out.print(a.getNome() + " | "));
        System.out.println();
    }

    public void mostrarRede() {
        System.out.println("\n=== REDE SOCIAL ===");
        amizades.forEach((p, amigos) -> {
            System.out.print(p.getNome() + " -> ");
            amigos.forEach(a -> System.out.print(a.getNome() + " "));
            System.out.println();
        });
    }

    public void salvarFicheiro(String nome) throws IOException {
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nome));
        oos.writeObject(this);
        oos.close();
        System.out.println("\nRede salva em: " + nome);
    }

    public static GrafoRedeSocial recarregarFicheiro(String nome) throws IOException, ClassNotFoundException {
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nome));
        GrafoRedeSocial g = (GrafoRedeSocial) ois.readObject();
        ois.close();
        System.out.println("Rede carregada de: " + nome);
        return g;
    }
}
