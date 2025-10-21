package Model;

import java.util.Scanner;

public class UserFactoryMethod {
    public static User criarUsuario(String tipo, Scanner sc) {
        System.out.print("Digite o nome: ");
        String nome = sc.nextLine();

        String email;
        boolean valido;
        do {
            System.out.print("Digite o email: ");
            email = sc.nextLine();
            valido = User.validarEmail(email);
            if (!User.validarEmail(email)) {
                System.out.println("Email inválido! Tente novamente...");
            }
        } while (!valido);

        String senha;
        do {
            System.out.print("Digite a senha (minímo 6 caracteres): ");
            senha = sc.nextLine();
            valido = User.validarSenha(senha);
            if(!User.validarSenha(senha)){
                System.out.println("Senha muito curta! Tente novamente...");
            }
        }while (!valido);

        if(tipo.equalsIgnoreCase("cliente")){
            String cpf;
            do {
                System.out.print("Digite o CPF (11 dígitos): ");
                cpf = sc.nextLine();
                valido = Cliente.validarCPF(cpf);
                if (!Cliente.validarCPF(cpf)){
                    System.out.println("Documento inválido! Tente novamente...");
                }
            }while(!valido);
            return new Cliente(1,nome, email, senha, cpf);
        }

        if(tipo.equalsIgnoreCase("prestador")){
            String cpfCnpj;
            do {
                System.out.print("Digite o CPF ou CNPJ: ");
                cpfCnpj = sc.nextLine();
                valido = Prestador.validarCNPJ(cpfCnpj);
                if(!Prestador.validarCNPJ(cpfCnpj)){
                    System.out.println("Documento inválido! CPF OU CNPJ não possuem os dígitos válidos!");
                }
            }while (!valido);
            return new Prestador(1,nome, email, senha, cpfCnpj);
        }
        System.out.print("Tipo de usuário inválido!");
        return null;
    }
}
