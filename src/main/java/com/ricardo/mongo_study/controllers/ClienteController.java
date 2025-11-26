package com.ricardo.mongo_study.controllers;

import com.ricardo.mongo_study.dtos.ClienteDTO;
import com.ricardo.mongo_study.models.Cliente;
import com.ricardo.mongo_study.services.ClienteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService clienteService;
    @PostMapping("/cadastro")
    public ResponseEntity<Cliente> cadastrarCliente(@RequestBody ClienteDTO clienteDTO) {
        return ResponseEntity.ok(clienteService.cadastrarCliente(clienteDTO));
    }

    @GetMapping("buscar")
    public ResponseEntity<List<Cliente>> buscarTodosClientes(){
        return ResponseEntity.ok(clienteService.buscarTodasClientes());
    }


    @GetMapping("buscar/{id}")
    public ResponseEntity<Cliente> buscarCliente(@PathVariable(value = "id") String id ){
        return ResponseEntity.ok(clienteService.buscarClientePorId(id));
    }

    @DeleteMapping("deletar/{id}")
    public ResponseEntity<Void> deletarCliente(@PathVariable(value = "id") String id ){
        clienteService.deletarClientePorId(id);
        return ResponseEntity.noContent().build();
    }
}
