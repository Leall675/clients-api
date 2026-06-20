package com.leall.clients.application.port.in;

import com.leall.clients.application.domain.model.Client;

public interface CreateClientUseCase {

    void create(Client client);
    
}
