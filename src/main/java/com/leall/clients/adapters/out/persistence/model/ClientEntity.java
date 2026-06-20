package com.leall.clients.adapters.out.persistence.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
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
@Entity
@Table(name = "TB_MS_CLIENTE")
public class ClientEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CD_CLIENTE")
    private Long id;

    @Column(name = "NM_CLIENTE")
    private String name;

    @Column(name = "NR_CPF", length = 11)
    private String cpf;

    @Column(name = "DS_EMAIL")
    private String email;

    @Column(name = "DS_TELEFONE")
    private String phone;

    @OneToOne(mappedBy = "client", cascade = CascadeType.ALL, orphanRemoval = true)
    private AddressEntity address;

    @Column(name = "DT_NASCIMENTO")
    private LocalDate birthDate;

    @Column(name = "DT_CRIACAO")
    private LocalDateTime createdAt;
}
