package com.example.cliente.controllers;

import com.example.cliente.dtos.ClienteRequestDTO;
import com.example.cliente.entidade.Cliente;
import com.example.cliente.repositorios.ClientesRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/clientes")
public class ClientesController {

    private ClientesRepository clientesRepository;

    public ClientesController(ClientesRepository clientesRepository) {
        this.clientesRepository = clientesRepository;
    }

    @GetMapping("/listar")
    public ResponseEntity<List<Cliente>> listar(){
        List<Cliente> clienteList = clientesRepository.findAll();

        if(clienteList.isEmpty()){
            return ResponseEntity.status(204).body(null);
        }
        return ResponseEntity.ok(clienteList);
    }

    @PostMapping("/criar")
    public ResponseEntity<Cliente> criar(@RequestBody ClienteRequestDTO cliente){
        Cliente clientePersist = new Cliente();
        clientePersist.setNome(cliente.getNome());
        clientePersist.setEmail(cliente.getEmail());
        clientePersist.setIdade(cliente.getIdade());
        clientePersist.setDoucmento(cliente.getDocumento());

        Cliente retorno = clientesRepository.save(clientePersist);

        return ResponseEntity.status(201).body(retorno);
    }

    @PutMapping("/atualizar/{id}")
    public ResponseEntity<Cliente> atualizar(@RequestBody ClienteRequestDTO cliente, @PathVariable Long id){
    if(clientesRepository.existsById(id)) {
        Cliente clientePersist = new Cliente();
        clientePersist.setNome(cliente.getNome());
        clientePersist.setEmail(cliente.getEmail());
        clientePersist.setIdade(cliente.getIdade());
        clientePersist.setDoucmento(cliente.getDocumento());
        clientePersist.setId(id);

        Cliente retorno = clientesRepository.save(clientePersist);

        return  ResponseEntity.ok(retorno);
    }

    return ResponseEntity.badRequest().body(null);

    }

    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id){
        if(clientesRepository.existsById(id)){
            clientesRepository.deleteById(id);

            return  ResponseEntity.ok(null);
        }

        return ResponseEntity.badRequest().body(null);
    }
}

