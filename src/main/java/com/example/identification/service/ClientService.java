package com.example.identification.service;

import com.example.identification.model.ClientModel;
import com.example.identification.repository.ClientRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class ClientService {

    private final ClientRepository clientRepository;
    private final PasswordEncoder passwordEncoder;

    public ClientService(ClientRepository clientRepository, PasswordEncoder passwordEncoder) {
        this.clientRepository = clientRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public ClientModel save(ClientModel clientModel){
        var criptographSercret = passwordEncoder.encode(clientModel.getClientSecret());
        clientModel.setClientSecret(criptographSercret);
        return clientRepository.save(clientModel);
    }

    public ClientModel getClientById(String clientId){
        return clientRepository.findByClientId(clientId);
    }
}
