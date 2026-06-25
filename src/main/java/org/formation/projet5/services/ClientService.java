package org.formation.projet5.services;

import lombok.AllArgsConstructor;
import org.formation.projet5.dao.ClientR2dbcDao;
import org.formation.projet5.dao.FactureR2dbcDao;
import org.formation.projet5.models.ClientDto;
import org.springframework.stereotype.Service;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@AllArgsConstructor
public class ClientService {

    private final ClientR2dbcDao clientDao;
    private final FactureR2dbcDao factureDao;

    public Flux<ClientDto> getAllClients(String name, String email) {

        if(name != null) {
            return clientDao.findByNameLike(name);
        }

        if(email != null) {
            return clientDao.findByEmailLike(email);
        }

        return clientDao.findAll();
    }

    public Mono<ClientDto> findClientById(Integer id) {
        return clientDao.findById(id);
    }

    public Mono<ClientDto> saveClient(ClientDto client) {
        client.setId(null);
        return clientDao.save(client);
    }

    public Mono<ClientDto> updateClient(Integer id, ClientDto client) {

        return clientDao.findById(id)
                .flatMap(existing -> {
                    client.setId(id);
                    return clientDao.save(client);
                });
    }

    public Mono<Void> deleteClientById(Integer id) {
        return clientDao.deleteById(id);
    }

    public Mono<ClientDto> findClientWithFactures(Integer id) {

        return clientDao.findById(id)
                .flatMap(client ->
                        factureDao.findByIdClient(id)
                                .collectList()
                                .map(factures -> {
                                    client.setFactures(factures);
                                    return client;
                                })
                );
    }

    public Flux<ClientDto> getAllClientsByPage(int page, int size) {
        return clientDao.findPage(size, (long) page * size);
    }
}
