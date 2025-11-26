package com.ricardo.mongo_study.services;

import com.ricardo.mongo_study.dtos.ClienteDTO;
import com.ricardo.mongo_study.exceptions.ResourceNotFoundException;
import com.ricardo.mongo_study.models.Cliente;
import com.ricardo.mongo_study.repositories.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public Cliente cadastrarCliente(ClienteDTO clienteDTO) {
        return  clienteRepository.save(new Cliente(clienteDTO.getName(),clienteDTO.getEmail()));
    }

    public List<Cliente> buscarTodasClientes(){
        return clienteRepository.findAll();
    }

    public Cliente buscarClientePorId(String id){
        return clienteRepository.findById(id).orElse(null);
    }

    public void deletarClientePorId(String id){
        if (!clienteRepository.existsById(id)) {
            throw new ResourceNotFoundException("Cliente não encontrado: " + id);
        }
        clienteRepository.deleteById(id);

    }
}
