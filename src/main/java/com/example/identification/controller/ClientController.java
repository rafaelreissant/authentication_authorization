package com.example.identification.controller;

import com.example.identification.controller.dto.ClientDTO;
import com.example.identification.controller.mapper.ClientMapper;
import com.example.identification.service.ClientService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("client")
public class ClientController {

    private final ClientService clientService;
    private final ClientMapper clientMapper;

    public ClientController(ClientService clientService, ClientMapper clientMapper) {
        this.clientService = clientService;
        this.clientMapper = clientMapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('ADMIN')")
    public void save(@RequestBody ClientDTO clientDTO){
        var client = clientMapper.toModel(clientDTO);
         clientService.save(client);
    }
}
