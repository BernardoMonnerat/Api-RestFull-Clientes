package com.teste.LearningApi.Controller;


import com.teste.LearningApi.Exception.ClienteException;
import com.teste.LearningApi.Model.Cliente;
import com.teste.LearningApi.Services.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api")
public class ClienteController {


    private final ClientService clientService;

    public ClienteController(ClientService clientService) {
        this.clientService = clientService;
    }

    @GetMapping("/clientes")
    public ResponseEntity<List<Cliente>> listarClientes(){
        List<Cliente> clientes = clientService.listarCliente();
        return ResponseEntity.ok(clientes);
    }

    @GetMapping("/clientes/{id}")
    public ResponseEntity<Cliente> buscarCliente(@PathVariable int id, @RequestParam(required = false) String nome){
        Cliente cliente = clientService.buscarCliente(id, nome);
        return ResponseEntity.ok(cliente);
    }


    @PostMapping("/clientes")
    public ResponseEntity <?> addCliente(@RequestBody Cliente clienteNovo){

           Cliente cliente = clientService.adicionarCliente(clienteNovo);
           return ResponseEntity.created(URI.create("/clientes/" + cliente.getId())).body(cliente);

    }

    @PatchMapping("/clientes/{id}")
    public ResponseEntity<?> atualizarCliente(@PathVariable int id, @RequestBody Cliente clienteAtulizado){
        Cliente cliente = clientService.atualizarCliente(id, clienteAtulizado);
        return ResponseEntity.ok(cliente);
    }

    @DeleteMapping("/clientes/deletar/{id}")
    public ResponseEntity<Void>deletarCliente(@PathVariable int id){

        clientService.deletarCliente(id);
        return ResponseEntity.noContent().build();
    }

}
