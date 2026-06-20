package com.leall.clients.adapters.in.converter;

import org.springframework.stereotype.Component;

import com.leall.clients.adapters.in.dto.AddressDTORequest;
import com.leall.clients.adapters.in.dto.CreateClientDTORequest;
import com.leall.clients.application.domain.model.Address;
import com.leall.clients.application.domain.model.Client;

@Component
public class ClientConverter {
    
    public Client toDomain(CreateClientDTORequest request) {
        return Client.builder()
            .name(request.getName())
            .cpf(request.getCpf())
            .email(request.getEmail())
            .phone(request.getPhone())
            .birthDate(request.getBirthDate())
            .address(toDomainAddress(request.getAddress()))
            .build();
    }

    public Address toDomainAddress(AddressDTORequest request) {
        return Address.builder()
            .street(request.getStreet())
            .number(request.getNumber())
            .neighborhood(request.getNeighborhood())
            .city(request.getCity())
            .state(request.getState())
            .zipCode(request.getZipCode())
            .build();
    }
}
