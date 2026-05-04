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
public class ClientesController {

    @GetMapping("/listar/{id}")
    public ResponseEntity<Cliente> listarById(@PathVariable Long id){
        try{
            return ResponseEntity.ok(clientesService.listarById(id));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(null);
        } catch (Exception e ) {
            return ResponseEntity.internalServerError().body(null);
        }
    }

    @GetMapping("/listar/{nome}")
    public ResponseEntity<Cliente> listarByName(@PathVariable Long id, @PathVariable String nome, @PathVariable String email, @PathVariable int idade, @PathVariable String documento){


        try{
            return ResponseEntity.ok(clientesService.(id));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(null);
        } catch (Exception e ) {
            return ResponseEntity.internalServerError().body(null);
        }

    }

   private ClienteService clientesService;

    @GetMapping("/listar")
    public ResponseEntity<List<Cliente>> listar(ClienteFiltroDTO filtro){
        List<Cliente> clienteList = clientesService.listar(filtro);

        if(clienteList.isEmpty()){
            return ResponseEntity.status(204).body(null);
        }
        return ResponseEntity.ok(clientesService.listar(filtro));
    }

    @PostMapping("/criar")
    public ResponseEntity<Cliente> criar(@RequestBody ClienteRequestDTO cliente){
        try {
            return ResponseEntity.ok(clientesService.criar(cliente));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(null);

        }
    }

    @PutMapping("/atualizar/{id}")
    public ResponseEntity<Cliente> atualizar(@RequestBody ClienteRequestDTO cliente, @PathVariable Long id) {
        try {
            return ResponseEntity.ok(clientesService.atualizar(id, cliente));

        } catch (RuntimeException e ) {
            return ResponseEntity.badRequest().body(null);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(null);
        }
    }


    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        try {
            clientesService.deletar(id);
            return ResponseEntity.ok(null);

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(null);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(null);
        }
    }
    }


