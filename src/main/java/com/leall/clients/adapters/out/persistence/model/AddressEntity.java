package com.leall.clients.adapters.out.persistence.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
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
@Table(name = "TB_MS_ENDERECO")
public class AddressEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CD_ENDERECO")
    private Long id;

    @Column(name = "DS_RUA")
    private String street;

    @Column(name = "NR_NUMERO")
    private String number;

    @Column(name = "DS_BAIRRO")
    private String neighborhood;

    @Column(name = "DS_CIDADE")
    private String city;

    @Column(name = "SG_ESTADO", length = 2)
    private String state;

    @Column(name = "DS_CEP", length = 9)
    private String zipCode;

    @OneToOne
    @JoinColumn(name = "CD_CLIENTE", nullable = false, unique = true)
    private ClientEntity client;
}
