package com.example.cliente.services;


import com.example.cliente.dtos.ClienteFiltroDTO;
import com.example.cliente.dtos.ClienteRequestDTO;
import com.example.cliente.entidade.Cliente;
import com.example.cliente.repositorios.ClientesRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {
    private ClientesRepository clientesRepositorio;

    public ClienteService(ClientesRepository clientesRepositorio) {
        this.clientesRepositorio = clientesRepositorio;
    }

    public List<Cliente> listar(ClienteFiltroDTO filtro) {
        if(filtro.getNome() != null){
            return ClientesRepository.findByName(filtro.getNome());
        }
        if (filtro.getEmail() != null){
            return ClientesRepository.findByEmail(filtro.getEmail());
        }
        if (filtro.getIdade() == null){
            return ClientesRepository.findByIdade(filtro.getIdade());
        }
        if(filtro.getDocumento() != null){
            return ClientesRepository.findByDocumento(filtro.getDocumento());
        }
        return clientesRepositorio.findAll();
    }

    public Cliente criar(ClienteRequestDTO cliente) {
        Cliente clientePersist = this.clientesRequestDtoParaClientes(cliente);

        return clientesRepositorio.save(clientePersist);

    }

    public  Cliente atualizar(Long id, ClienteRequestDTO cliente) {
        if(clientesRepositorio.existsById(id)) {
            Cliente clientePersist = this.clientesRequestDtoParaClientes(cliente);
            clientePersist.setId(id);

            return clientesRepositorio.save(clientePersist);

        }
        throw new RuntimeException("Usuário não encontrado");

    }

    public void deletar(Long id) {
        if(clientesRepositorio.existsById(id)){
            clientesRepositorio.deleteById(id);
        }

        throw new RuntimeException("Cliente não encontrado");

    }

    public Cliente listarById(Long id){
        if(clientesRepositorio.existsById(id)){
            return clientesRepositorio.findById(id).get();
        }
        throw new RuntimeException("Carro não existe!");
    }



    private Cliente clientesRequestDtoParaClientes(ClienteRequestDTO entrada) {
        Cliente saida = new Cliente();
        saida.setNome(entrada.getNome());
        saida.setIdade(entrada.getIdade());
        saida.setEmail(entrada.getEmail());

        return saida;
    }


}
