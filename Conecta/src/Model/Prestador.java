package Model;

import java.util.regex.Pattern;

public class Prestador extends User{
    private String cpf_cnpj;
    private double avaliacaoMedia;

    public Prestador(int contadorId, String name, String email, String senha, String cpf_cnpj){
        super(contadorId, name, email, senha);
        this.cpf_cnpj = cpf_cnpj;
        this.avaliacaoMedia = avaliacaoMedia;
    }

    public String getCpf_cnpj(){return cpf_cnpj;}
    public double getAvaliacaoMedia(){return avaliacaoMedia;}

    //Validar CPF ou CNPJ
    public static boolean validarCNPJ(String cpf_cnpj){
        //Remove o que não for número
        cpf_cnpj = cpf_cnpj.replace("\\D", "");
        if(cpf_cnpj.length() == 11){
            return Pattern.matches("\\d{11}", cpf_cnpj);
        }else if (cpf_cnpj.length() == 14){
            return Pattern.matches("\\d{14}", cpf_cnpj);
        }else {
            return false;
        }
    }

    public static String mascararSenha(String senha) {
        if (senha == null || senha.isEmpty()) return "";
        return new String(new char[senha.length()]).replace('\0', '*');
    }

    @Override
    public void exibirInformacoes(){
        System.out.println("==== PRESTADOR ====");
        System.out.println("Nome: " + nome);
        System.out.println("Email: " + email);
        System.out.println("Senha: " + mascararSenha(this.senha));
        System.out.println("Avaliação Média: " + avaliacaoMedia);
    }
}
