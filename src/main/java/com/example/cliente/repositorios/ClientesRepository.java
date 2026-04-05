package com.example.cliente.repositorios;

import com.example.cliente.entidade.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientesRepository  extends JpaRepository <Cliente,Long> {
}
