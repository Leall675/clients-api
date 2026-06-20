package com.leall.clients.adapters.in.web.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.leall.clients.adapters.in.converter.ClientConverter;
import com.leall.clients.adapters.in.dto.CreateClientDTORequest;
import com.leall.clients.application.port.in.CreateClientUseCase;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/v1/clients")
@RequiredArgsConstructor
public class ClientController {

    private final CreateClientUseCase createClientUseCase;
    private final ClientConverter clientConverter;
    
    @PostMapping
    public ResponseEntity<Void> createClient(@RequestBody @Valid CreateClientDTORequest request) {
        var clientDomain = clientConverter.toDomain(request);
        createClientUseCase.create(clientDomain);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
