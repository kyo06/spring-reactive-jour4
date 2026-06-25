package org.formation.projet5.controllers;


import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.formation.projet5.models.ClientDto;
import org.formation.projet5.services.ClientService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v2/clients")
@AllArgsConstructor
public class ClientController {

    private final ClientService clientService;

    @GetMapping
    public Flux<ClientDto> getAllClients(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String email) {

        return clientService.getAllClients(name, email);
    }

    @GetMapping("/{id}")
    public Mono<ResponseEntity<ClientDto>> getClientById(
            @PathVariable Integer id) {

        return clientService.findClientById(id)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Mono<ResponseEntity<ClientDto>> createClient(
            @RequestBody @Valid ClientDto clientDto) {

        return clientService.saveClient(clientDto)
                .map(ResponseEntity::ok);
    }

    @PutMapping("/{id}")
    public Mono<ResponseEntity<ClientDto>> updateClient(
            @PathVariable Integer id,
            @RequestBody @Valid ClientDto clientDto) {

        return clientService.updateClient(id, clientDto)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> removeClientById(
            @PathVariable Integer id) {

        return clientService.deleteClientById(id)
                .then(Mono.just(
                        ResponseEntity.noContent().build()
                ));
    }
}
