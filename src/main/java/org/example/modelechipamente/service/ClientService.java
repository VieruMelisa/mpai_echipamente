package org.example.modelechipamente.service;

import org.example.modelechipamente.model.Client;
import org.example.modelechipamente.repository.ClientRepository;
import org.example.modelechipamente.response.ClientResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClientService {
    @Autowired
    private ClientRepository clientRepository;

    public List<ClientResponse> getAll(){
        return clientRepository
                .findAll()
                .stream()
                .map(client ->
                        new ClientResponse(
                                client.getId(),
                                client.getName(),
                                client.getEmail()
                        )).toList();
    }

    public Optional<Client> getClient(Long id){
        return clientRepository.findById(id);
    }
}
