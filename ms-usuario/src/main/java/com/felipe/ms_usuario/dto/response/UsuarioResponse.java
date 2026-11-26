package com.felipe.ms_usuario.dto.response;

import java.util.UUID;

public record UsuarioResponse(
    UUID idUsuario,
    String nome,
    String email
) {
}
