package org.example;

import java.util.Scanner;

public class Main {

    private static GerenciamentoUsuarios gerenciadorU = new GerenciamentoUsuarios();
    private static GerenciamentoManga gerenciadorM = new GerenciamentoManga();
    private static Scanner scn = new Scanner(System.in);

    public static void main(String[] args) {
        //💡 O loop principal do programa agora vive aqui, no main.
        boolean sair = false;

        do {
            exibirMenuOpcoes(); // 1. Mostra as opções.
            int opcao = scn.nextInt(); // 2. Lê a escolha do usuário.
            scn.nextLine(); // 3. 🧹 LIMPA o "Enter" que sobrou. ESSA É A LINHA MÁGICA!

            switch (opcao) {
                case 1:
                    cadastrarUsuario();
                    break;
                case 2:
                    deletarUsuario();
                    break;
                case 3:
                    gerenciadorU.listarUsuarios();
                    break;
                case 4:
                    gerenciadorM.listarTodosOsMangas();
                    break;
                case 5:
                    System.out.println("Saindo do sistema... Até logo! 👋");
                    sair = true;
                    break;
                default:
                    System.out.println("❌ Opção inválida! Por favor, tente novamente.");
                    break;
            }
        } while(!sair);

        scn.close();
    }

    private static void exibirMenuOpcoes() {
        System.out.println("\n===== MENU DE OPÇÕES =====");
        System.out.println("1. Cadastrar novo usuário");
        System.out.println("2. Deletar um usuário");
        System.out.println("3. Listar todos os usuários");
        System.out.println("4. Listar todos os mangás");
        System.out.println("5. Sair");
        System.out.println("==========================");
        System.out.print("Escolha uma opção: ");
    }
    private static void cadastrarUsuario() {
        System.out.println("\n--- Cadastro de Novo Usuário ---");


        System.out.print("Digite o seu nome: ");
        String nomeU = scn.nextLine();

        System.out.print("Digite o seu CPF: ");
        String cpfU = scn.nextLine();

        System.out.print("Digite o seu e-mail: ");
        String emailU = scn.nextLine();

        System.out.print("Digite a sua senha: ");
        String senhaU = scn.nextLine();

        gerenciadorU.criarUsuario(nomeU, cpfU, emailU, senhaU);
    }

    private static void deletarUsuario() {
        System.out.println("\n--- Deletar Usuário ---");
        System.out.print("Digite o ID do usuário que deseja deletar: ");
        int idDel = scn.nextInt();
        scn.nextLine();

        gerenciadorU.deletarUsuario(idDel);
    }
}
