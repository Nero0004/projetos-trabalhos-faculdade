package com.example.apispring.controller;

import com.example.apispring.model.Cliente;
import com.example.apispring.repository.ClienteRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteRepository clienteRepository;

    public ClienteController(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @GetMapping
    public List<Cliente> findAll() {
        return clienteRepository.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Cliente adicionar(@RequestBody Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    @DeleteMapping("/excluir/{id}")
    public ResponseEntity<Void> deletarCliente(@PathVariable Long id) {
        if(!clienteRepository.existsById(id)) {
             return ResponseEntity.notFound().build();
        }

        clienteRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/editar/{id}")
    public ResponseEntity<Cliente> atualizarCliente(
            @PathVariable Long id,
            @RequestBody Cliente clienteAtualizado){
        if(!clienteRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        Cliente clienteExistente = clienteRepository.findById(id).orElse(null);
        if (clienteExistente != null) {
            clienteAtualizado.setNome(clienteAtualizado.getNome());
            Cliente clienteAtualizadoNoBanco = clienteRepository.save(clienteExistente);
            return ResponseEntity.ok(clienteAtualizadoNoBanco);
        }else{
            return ResponseEntity.notFound().build();
        }

    }
}
