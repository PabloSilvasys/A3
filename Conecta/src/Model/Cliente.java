package Model;

import java.util.regex.Pattern;

public class Cliente extends User{
    private String cpf;

    public Cliente(int contadorId, String nome, String email, String senha, String cpf){
        super(contadorId, nome, email, senha);
        this.cpf = cpf;
    }

    public String getCpf(){return cpf;}

    //Validar CPF
    public static boolean validarCPF(String cpf){
        String padrao = "^\\d{3}\\.?\\d{3}\\.?\\d{3}-?\\d{2}$";
        return Pattern.matches(padrao,cpf);
    }

    public static String mascararSenha(String senha) {
        if (senha == null || senha.isEmpty()) return "";
        return new String(new char[senha.length()]).replace('\0', '*');
    }

    @Override
    public void exibirInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.println("Email: " + email);
        System.out.println("Senha: " + mascararSenha(this.senha));
    }
}
