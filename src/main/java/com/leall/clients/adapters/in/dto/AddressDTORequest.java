package com.leall.clients.adapters.in.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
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
public class AddressDTORequest {

    @NotBlank(message = "O campo 'street' é obrigatório")
    private String street;

    @NotBlank(message = "O campo 'number' é obrigatório")
    private String number;

    @NotBlank(message = "O campo 'neighborhood' é obrigatório")
    private String neighborhood;

    @NotBlank(message = "O campo 'city' é obrigatório")
    private String city;

    @NotBlank(message = "O campo 'state' é obrigatório")
    @Pattern(regexp = "[A-Z]{2}", message = "O estado deve ser a sigla UF com 2 letras maiúsculas")
    private String state;

    @NotBlank(message = "O campo 'zipCode' é obrigatório")
    @Pattern(regexp = "^(\\d{8}|\\d{5}-\\d{3})$", message = "O CEP deve ter 8 dígitos ou o formato 00000-000")
    private String zipCode;
}
