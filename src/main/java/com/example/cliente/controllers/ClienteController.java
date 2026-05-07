package com.example.cliente.controllers;

import com.example.cliente.dtos.ClienteFiltroDTO;
import com.example.cliente.dtos.ClienteRequestDTO;
import com.example.cliente.entidade.Cliente;
import com.example.cliente.services.ClienteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService clientesService;

    public ClienteController(ClienteService clientesService) {
        this.clientesService = clientesService;
    }


    @GetMapping("/listar")
    public ResponseEntity<List<Cliente>> listar(ClienteFiltroDTO filtro) {
        List<Cliente> clienteList = clientesService.listar(filtro);

        if (clienteList.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(clienteList);
    }

    // Listar por ID
    @GetMapping("/listar/{id}")
    public ResponseEntity<Cliente> listarPorId(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(clientesService.listarById(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/listar/nome")
    public ResponseEntity<List<Cliente>> listarPorNome(@RequestParam String nome) {
        ClienteFiltroDTO filtro = new ClienteFiltroDTO();
        filtro.setNome(nome);
        return ResponseEntity.ok(clientesService.listar(filtro));
    }

    // Listar por email usando igualdade
    @GetMapping("/listar/email")
    public ResponseEntity<List<Cliente>> listarPorEmail(@RequestParam String email) {
        ClienteFiltroDTO filtro = new ClienteFiltroDTO();
        filtro.setEmail(email);
        return ResponseEntity.ok(clientesService.listar(filtro));
    }

    // Listar por idade maior que
    @GetMapping("/listar/idade")
    public ResponseEntity<List<Cliente>> listarPorIdade(@RequestParam int idade) {
        ClienteFiltroDTO filtro = new ClienteFiltroDTO();
        filtro.setIdade(idade);
        return ResponseEntity.ok(clientesService.listar(filtro));
    }

    // Criar cliente
    @PostMapping("/criar")
    public ResponseEntity<Cliente> criar(@RequestBody ClienteRequestDTO cliente) {
        try {
            return ResponseEntity.ok(clientesService.criar(cliente));
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // Atualizar cliente
    @PutMapping("/atualizar/{id}")
    public ResponseEntity<Cliente> atualizar(@RequestBody ClienteRequestDTO cliente, @PathVariable Long id) {
        try {
            return ResponseEntity.ok(clientesService.atualizar(id, cliente));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    // Deletar cliente
    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        try {
            clientesService.deletar(id);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}
