package service;

import model.Cliente;
import repository.IRepositorioCliente;
import exceptions.*;

import java.util.List;

public class ClienteService {
    private IRepositorioCliente repositorio;

    public ClienteService(IRepositorioCliente repositorio) {
        this.repositorio = repositorio;
    }

    public void cadastrarCliente(String id, String nome, String email) {
        if (id == null || id.isBlank() || nome == null || nome.isBlank()) {
            throw new ClienteInvalidoException("ID e nome não podem ser vazios.");
        }

        if (!email.contains("@") || !email.contains(".")) {
            throw new EmailInvalidoException();
        }

        if (repositorio.buscarPorId(id) != null) {
            throw new IdDuplicadoException();
        }

        Cliente cliente = new Cliente(id, nome, email);
        repositorio.adicionar(cliente);
    }

    public List<Cliente> listarClientes() {
        return repositorio.listar();
    }
}
