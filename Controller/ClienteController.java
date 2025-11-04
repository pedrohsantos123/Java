package controller;

import model.Cliente;
import service.ClienteService;
import exceptions.*;

import java.util.List;

public class ClienteController {
    private ClienteService service;

    public ClienteController(ClienteService service) {
        this.service = service;
    }

    public void cadastrarCliente(String id, String nome, String email) {
        try {
            service.cadastrarCliente(id, nome, email);
            System.out.println("✅ Cliente cadastrado com sucesso!");
        } catch (IdDuplicadoException e) {
            System.out.println("❌ Erro: ID já cadastrado.");
        } catch (EmailInvalidoException e) {
            System.out.println("❌ Erro: Email inválido.");
        } catch (ClienteInvalidoException e) {
            System.out.println("❌ Erro: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("⚠️ Erro inesperado: " + e.getMessage());
        }
    }

    public void listarClientes() {
        List<Cliente> clientes = service.listarClientes();
        if (clientes.isEmpty()) {
            System.out.println("📭 Nenhum cliente cadastrado.");
        } else {
            clientes.forEach(System.out::println);
        }
    }
}
