package com.example.cliente.repositorios;

import com.example.cliente.entidade.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClientesRepository  extends JpaRepository <Cliente,Long> {

    List<Cliente> findByNomeContaining(String nome);

    List<Cliente> findByEmail(String email);

    List<Cliente> findByIdade (int idade);

    List<Cliente> findByDocumento(String documento);
}
