package com.felipe.ms_usuario.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UsuarioRequest(
    @NotBlank(message = "O campo 'nome' é obrigatório.")
    @Size(max = 255, message = "O nome deve ter até 255 caracteres.")
    String nome,


    @NotBlank(message = "O campo 'email' é obrigatório.")
    @Email(
            regexp = "^[^@\\s]+@[^@\\s]+\\.[a-zA-Z]{2,}$",
            message = "O e-mail informado é inválido."
    )
    @Size(max = 255, message = "O e-mail deve ter até 255 caracteres.")
    String email
) {
}
