package data.light.academy;

import data.light.academy.model.Cliente;
import data.light.academy.service.ClienteService;
import data.light.academy.util.CSVUtil;

import java.util.Scanner;

/**
 * Classe principal do Sistema Data's Light Academy
 * Sistema de Login e Gerenciamento de Clientes
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static Cliente clienteLogado = null;

    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println("    DATA'S LIGHT ACADEMY - SISTEMA LOGIN     ");
        System.out.println("==============================================");
        System.out.println();

        // Inicializa o sistema
        CSVUtil.inicializarArquivo();

        boolean sistemaAtivo = true;

        while (sistemaAtivo) {
            try {
                if (clienteLogado == null) {
                    sistemaAtivo = exibirMenuPrincipal();
                } else {
                    sistemaAtivo = exibirMenuLogado();
                }
            } catch (Exception e) {
                System.err.println("Erro inesperado: " + e.getMessage());
                System.out.println("Pressione ENTER para continuar...");
                scanner.nextLine();
            }
        }

        System.out.println("\nObrigado por usar o sistema Data's Light Academy!");
        System.out.println("Sistema encerrado.");
        scanner.close();
    }

    /**
     * Exibe o menu principal (quando não há cliente logado)
     * @return false se usuário escolher sair, true caso contrário
     */
    private static boolean exibirMenuPrincipal() {
        System.out.println("\n=============== MENU PRINCIPAL ===============");
        System.out.println("1. Fazer Login");
        System.out.println("2. Cadastrar Novo Cliente");
        System.out.println("0. Sair do Sistema");
        System.out.println("=============================================");
        System.out.print("Escolha uma opção: ");

        try {
            String opcao = scanner.nextLine().trim();

            switch (opcao) {
                case "1":
                    realizarLogin();
                    break;
                case "2":
                    realizarCadastro();
                    break;
                case "0":
                    return false;
                default:
                    System.err.println("Opção inválida! Tente novamente.");
            }

        } catch (Exception e) {
            System.err.println("Erro ao processar opção: " + e.getMessage());
        }

        return true;
    }

    /**
     * Exibe o menu para cliente logado
     * @return false se usuário escolher sair, true caso contrário
     */
    private static boolean exibirMenuLogado() {
        System.out.println("\n==============================================");
        System.out.println("       Bem-vindo ao Data's Light Academy!     ");
        System.out.println("==============================================");
        System.out.println("Cliente: " + clienteLogado.getNome());
        System.out.println("==============================================");
        System.out.println("0. Sair do Sistema");
        System.out.println("==============================================");
        System.out.print("Escolha uma opção: ");

        try {
            String opcao = scanner.nextLine().trim();

            if (opcao.equals("0")) {
                if (clienteLogado != null) {
                    ClienteService.fazerLogout(clienteLogado);
                }
                return false;
            } else {
                System.err.println("Opção inválida! Tente novamente.");
            }

        } catch (Exception e) {
            System.err.println("Erro ao processar opção: " + e.getMessage());
        }

        return true;
    }

    /**
     * Realiza o processo de login
     */
    private static void realizarLogin() {
        System.out.println("\n=== REALIZANDO LOGIN ===");

        Cliente cliente = ClienteService.fazerLoginInterativo(scanner);

        if (cliente != null) {
            clienteLogado = cliente;
            System.out.println("Redirecionando para área do cliente...");
        } else {
            System.out.println("Falha no login. Tente novamente.");
        }

        pausar();
    }

    /**
     * Realiza o processo de cadastro
     */
    private static void realizarCadastro() {
        System.out.println("\n=== CADASTRANDO UM NOVO CLIENTE ===");

        Cliente cliente = ClienteService.cadastrarClienteInterativo(scanner);

        if (cliente != null) {
            System.out.println("Deseja fazer login agora? (s/n): ");
            String resposta = scanner.nextLine().trim().toLowerCase();

            if (resposta.equals("s") || resposta.equals("sim")) {
                clienteLogado = cliente;
                System.out.println("Login automático realizado!");
                System.out.println("Redirecionando para área do cliente...");
            }
        } else {
            System.out.println("Falha no cadastro. Tente novamente.");
        }

        pausar();
    }

    /**
     * Pausa a execução até o usuário pressionar ENTER
     */
    private static void pausar() {
        System.out.println("\nPressione ENTER para continuar...");
        scanner.nextLine();
    }
}