package com.teste.LearningApi.Services;

import com.teste.LearningApi.Exception.ClienteException;
import com.teste.LearningApi.Model.Cliente;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ClientService {


    public List<Cliente> clientes = gerarCliente();

    public List<Cliente> gerarCliente(){

        List<Cliente> clientes = new ArrayList<>();

        clientes.add(new Cliente(1, "Gabrielly", "bibizinhadobe@gmail.ccom"));
        clientes.add(new Cliente(2, "Bernardo", "bedabibizinha@gmail.ccom"));
        clientes.add(new Cliente(3, "Jade", "nossajadoca@gmail.ccom"));

        return clientes;
    }

    public List<Cliente> listarCliente(){
        return clientes;
    }

    public Cliente buscarCliente(Integer id, String name){
             Cliente cliente = clientes.stream().
                findFirst().
                filter(c -> c.getId() == id).
               or(() -> clientes
                       .stream()
                       .filter(c -> c.getName() == name)
                       .findFirst()).orElseThrow(() -> new ClienteException("Cliente nao encontrado!"));

        return cliente;
    }

    public Cliente adicionarCliente(Cliente cliente){
        validarDadosClienteNovo(cliente);
          clientes.add(cliente);
          return cliente;
    }
    public void validarDadosClienteNovo(Cliente clienteNovo){
        if(clienteNovo.getId() == null){
            throw new ClienteException("Erro! Id não pode ser nulo.");
        }

        clientes.stream()
                .filter(c -> c.getId().equals(clienteNovo.getId()))
                .findFirst()
                .ifPresent(cliente -> {
                       throw new ClienteException("Ja existe um cliente com esse id!");
                });
        if (clienteNovo.getName() == null){
            throw new ClienteException("Erro! O nome nao pode se nulo.");
        }
        if(clienteNovo.getEmail() == null){
            throw new ClienteException("Erro! Email nao pode ser nulo.");
        }
    }


    public Cliente atualizarCliente(Integer id, Cliente clienteAtualizado){
        return clientes.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .map(clienteExistente -> atulizarClienteExistente(clienteExistente, clienteAtualizado))
                .orElseThrow(() -> new ClienteException("Cliente com id: " + id + ", nao foi encontado!"));

    }

    private Cliente atulizarClienteExistente(Cliente clienteExistente, Cliente clienteAtualizado){
        if(clienteAtualizado.getName() != null){
            clienteExistente.setName(clienteAtualizado.getName());
        }
        if(clienteAtualizado.getEmail() != null){
            clienteExistente.setEmail(clienteAtualizado.getEmail());
        }

        return clienteExistente;
    }

    public void deletarCliente(Integer id){
        Cliente cliente = clientes.stream()
                        .filter(c -> c.getId() == id)
                        .findFirst()
                        .orElseThrow(() -> new ClienteException("Usuario com o ID: " + id + ", nao foi encontrado"));

        clientes.remove(cliente);

    }


}
