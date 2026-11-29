package com.felipe.ms_usuario.dto.request;

import java.util.UUID;

public record EmailRequest(
        UUID idUsuario,
        String emailDestinatario,
        String assunto,
        String corpo
) {
}
