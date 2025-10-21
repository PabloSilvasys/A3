package Model;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<User> usuario = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int opcao;
        do {
            System.out.println("==== MENU ====");
            System.out.print("1-Cadastrar cliente\n2-Cadastrar prestador\n3-Lista usuários\n0-Sair");
            System.out.print("\nEscolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao){
                case 1:
                    User cliente = UserFactoryMethod.criarUsuario("cliente", sc);
                    if(cliente != null)
                        usuario.add(cliente);
                    System.out.println("Cliente cadastrado com sucesso!");
                    break;
                case 2:
                    User prestador = UserFactoryMethod.criarUsuario("prestador", sc);
                    if(prestador != null)
                        usuario.add(prestador);
                    System.out.println("Prestador cadastrado com sucesso!");
                    break;
                case 3:
                    System.out.println("=== USUÁRIOS CADASTRADOS ===");
                    for(User u : usuario){
                        u.exibirInformacoes();
                    }
                    break;
                case 0:
                    System.out.println("Saindo...");
                default:
                    System.out.println("Opção Inválida!");
            }
        }while (opcao != 0);

        sc.close();
    }
}
