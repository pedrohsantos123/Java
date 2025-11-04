package ui;

import controller.ClienteController;
import service.ClienteService;
import repository.RepositorioClienteMemoria;

import java.util.Scanner;

public class MenuCliente {
    private ClienteController controller;
    private Scanner scanner = new Scanner(System.in);

    public MenuCliente() {
        controller = new ClienteController(new ClienteService(new RepositorioClienteMemoria()));
    }

    public void exibirMenu() {
        int opcao;
        do {
            System.out.println("\n=== Menu Clientes ===");
            System.out.println("1. Cadastrar Cliente");
            System.out.println("2. Listar Clientes");
            System.out.println("0. Voltar");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1 -> cadastrar();
                case 2 -> controller.listarClientes();
                case 0 -> System.out.println("Voltando...");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private void cadastrar() {
        System.out.print("ID: ");
        String id = scanner.nextLine();
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();

        controller.cadastrarCliente(id, nome, email);
    }
}
