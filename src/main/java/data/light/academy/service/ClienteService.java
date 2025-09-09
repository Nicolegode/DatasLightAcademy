package data.light.academy.service;

import data.light.academy.model.Cliente;
import data.light.academy.util.CSVUtil;

import java.util.Scanner;

/**
 * Serviço responsável pelas operações de negócio relacionadas aos clientes
 */
public class ClienteService {

    /**
     * Cadastra um novo cliente no sistema
     * @param nome Nome do cliente
     * @param email Email do cliente
     * @param senha Senha do cliente
     * @param telefone Telefone do cliente
     * @return Cliente cadastrado ou null se houve erro
     */
    public static Cliente cadastrarCliente(String nome, String email, String senha, String telefone) {
        try {
            if (nome == null || nome.trim().isEmpty()) {
                System.err.println("Erro: Nome é obrigatório.");
                return null;
            }

            if (email == null || email.trim().isEmpty() || !email.contains("@")) {
                System.err.println("Erro: Email inválido.");
                return null;
            }

            if (senha == null || senha.length() < 4) {
                System.err.println("Erro: Senha deve ter pelo menos 4 caracteres.");
                return null;
            }

            if (telefone == null || telefone.trim().isEmpty()) {
                System.err.println("Erro: Telefone é obrigatório.");
                return null;
            }

            // Verifica se email já existe
            if (CSVUtil.emailJaExiste(email.trim())) {
                System.err.println("Erro: Email já cadastrado no sistema.");
                return null;
            }

            // Cria o cliente
            Cliente novoCliente = new Cliente();
            novoCliente.setNome(nome.trim());
            novoCliente.setEmail(email.trim().toLowerCase());
            novoCliente.setSenhaHash(Cliente.gerarHashSenha(senha));
            novoCliente.setTelefone(telefone.trim());

            // Salva no CSV (Persistência de Dados)
            if (CSVUtil.salvarCliente(novoCliente)) {
                System.out.println("Cliente cadastrado com sucesso!");
                return novoCliente;
            } else {
                System.err.println("Erro ao salvar cliente no sistema.");
                return null;
            }

        } catch (Exception e) {
            System.err.println("Erro inesperado ao cadastrar cliente: " + e.getMessage());
            return null;
        }
    }

    /**
     * Busca um cliente por email
     * @param email Email do cliente
     * @return Cliente encontrado ou null
     */
    public static Cliente buscarCliente(String email) {
        if (email == null || email.trim().isEmpty()) {
            System.err.println("Erro: Email não pode estar vazio.");
            return null;
        }

        try {
            Cliente cliente = CSVUtil.buscarClientePorEmail(email.trim());

            if (cliente == null) {
                System.out.println("Cliente não encontrado com o email: " + email);
                return null;
            }

            return cliente;

        } catch (Exception e) {
            System.err.println("Erro ao buscar cliente: " + e.getMessage());
            return null;
        }
    }

    /**
     * Realiza o login do cliente
     * @param email Email do cliente
     * @param senha Senha do cliente
     * @return Cliente logado ou null se credenciais inválidas
     */
    public static Cliente fazerLogin(String email, String senha) {
        if (email == null || email.trim().isEmpty()) {
            System.err.println("Erro: Email é obrigatório.");
            return null;
        }

        if (senha == null || senha.trim().isEmpty()) {
            System.err.println("Erro: Senha é obrigatória.");
            return null;
        }

        try {
            // Busca o cliente
            Cliente cliente = buscarCliente(email.trim());

            if (cliente == null) {
                System.err.println("Email não cadastrado no sistema.");
                return null;
            }

            // Verificação de senha
            if (cliente.verificarSenha(senha)) {
                System.out.println("Login realizado com sucesso!");
                System.out.println("Bem-vindo(a), " + cliente.getNome() + "!");
                return cliente;
            } else {
                System.err.println("Senha incorreta.");
                return null;
            }

        } catch (Exception e) {
            System.err.println("Erro inesperado durante o login: " + e.getMessage());
            return null;
        }
    }

    /**
     * Realiza cadastra interativo via terminal
     * @param scanner Scanner para leitura de dados
     * @return Cliente cadastrado ou null se cancelado
     */
    public static Cliente cadastrarClienteInterativo(Scanner scanner) {
        System.out.println("\n=== CADASTRO DE NOVO CLIENTE ===");

        try {
            System.out.print("Nome completo: ");
            String nome = scanner.nextLine().trim();

            if (nome.isEmpty()) {
                System.err.println("Nome não pode estar vazio.");
                return null;
            }

            System.out.print("Email: ");
            String email = scanner.nextLine().trim();

            if (email.isEmpty() || !email.contains("@")) {
                System.err.println("Email inválido.");
                return null;
            }

            // Verifica se email já existe antes de continuar
            if (CSVUtil.emailJaExiste(email)) {
                System.err.println("Este email já está cadastrado!");
                return null;
            }

            System.out.print("Senha (mínimo 4 caracteres): ");
            String senha = scanner.nextLine().trim();

            if (senha.length() < 4) {
                System.err.println("Senha deve ter pelo menos 4 caracteres.");
                return null;
            }

            System.out.print("Confirme a senha: ");
            String confirmaSenha = scanner.nextLine().trim();

            if (!senha.equals(confirmaSenha)) {
                System.err.println("Senhas não coincidem.");
                return null;
            }

            System.out.print("Telefone: ");
            String telefone = scanner.nextLine().trim();

            if (telefone.isEmpty()) {
                System.err.println("Telefone não pode estar vazio.");
                return null;
            }

            // Chama o método de cadastro
            return cadastrarCliente(nome, email, senha, telefone);

        } catch (Exception e) {
            System.err.println("Erro durante o cadastro: " + e.getMessage());
            return null;
        }
    }

    /**
     * Realiza login interativo via terminal
     * @param scanner Scanner para leitura de dados
     * @return Cliente logado ou null se cancelado
     */
    public static Cliente fazerLoginInterativo(Scanner scanner) {
        System.out.println("\n=== LOGIN NO SISTEMA ===");

        try {
            System.out.print("Email: ");
            String email = scanner.nextLine().trim();

            if (email.isEmpty()) {
                System.err.println("Email não pode estar vazio.");
                return null;
            }

            System.out.print("Senha: ");
            String senha = scanner.nextLine().trim();

            if (senha.isEmpty()) {
                System.err.println("Senha não pode estar vazia.");
                return null;
            }

            return fazerLogin(email, senha);

        } catch (Exception e) {
            System.err.println("Erro durante o login: " + e.getMessage());
            return null;
        }
    }

    /**
     * Simula logout do cliente
     * @param cliente Cliente logado
     */
    public static void fazerLogout(Cliente cliente) {
        if (cliente != null) {
            System.out.println("Logout realizado com sucesso!");
            System.out.println("Até logo, " + cliente.getNome() + "!");
        }
    }
}
