package Model;

import java.util.regex.Pattern;

public abstract class User {
    protected int contadorId = 1;
    protected String nome;
    protected String email;
    protected String senha;

    public User(int contadorId, String nome, String email, String senha) {
        this.contadorId = contadorId++;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
    }
    //Validação de e-mail
    public static boolean validarEmail(String email) {
        String padrao = "^[\\w._%+-]+@[\\w.-]+\\.[a-zA-Z]{2,}$";
        return Pattern.matches(padrao, email);
    }
    //Validar senha
    public static boolean validarSenha(String senha){
        return senha.length() >= 6;
    }

    public int getId(){return contadorId;}
    public String getNome(){return nome;}
    public String getEmail(){return email;}
    public String getSenha(){return senha;}

    public abstract void exibirInformacoes();
}
