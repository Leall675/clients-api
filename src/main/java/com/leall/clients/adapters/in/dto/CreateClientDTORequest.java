package com.leall.clients.adapters.in.dto;

import java.time.LocalDate;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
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
public class CreateClientDTORequest {

    @NotBlank(message = "O campo 'name' é obrigatório")
    private String name;

    @NotBlank(message = "O campo 'cpf' é obrigatório")
    @Pattern(regexp = "\\d{11}", message = "O CPF deve conter 11 dígitos numéricos")
    private String cpf;

    @NotBlank(message = "O campo 'email' é obrigatório")
    @Email(message = "O email deve ser válido")
    private String email;

    @NotBlank(message = "O campo 'phone' é obrigatório")
    @Pattern(regexp = "^\\d{10,11}$", message = "O telefone deve conter 10 ou 11 dígitos numéricos")
    private String phone;

    @NotNull(message = "O campo 'birthDate' é obrigatório")
    @Past(message = "A data de nascimento deve ser uma data no passado")
    private LocalDate birthDate;

    @Valid
    private AddressDTORequest address;
}
