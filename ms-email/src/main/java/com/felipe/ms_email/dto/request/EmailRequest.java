package com.felipe.ms_email.dto.request;

import java.util.UUID;

public record EmailRequest (
        UUID idUsuario,
        String emailDestinatario,
        String assunto,
        String corpo
){
}
