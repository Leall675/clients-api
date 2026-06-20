package com.leall.clients.application.domain.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Client {
    private Long id;
    private String name;
    private String cpf;
    private String email;
    private String phone;
    private Address address;
    private LocalDate birthDate;
    private LocalDateTime createdAt;
}
