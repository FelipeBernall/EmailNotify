package com.felipe.ms_usuario.producer;

import com.felipe.ms_usuario.dto.request.EmailRequest;
import com.felipe.ms_usuario.entity.Usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class EmailProducer {

    private final RabbitTemplate rabbitTemplate;

    @Value("${spring.rabbitmq.queue}")
    private String fila;

    public void publicarMensagem(Usuario usuario) {

        EmailRequest request = new EmailRequest(
                usuario.getIdUsuario(),
                usuario.getEmail(),
                "Bem-vindo ao EmailNotify!",
                "Olá, " + usuario.getNome() +
                        "! Seu cadastro foi realizado com sucesso."
        );

        rabbitTemplate.convertAndSend("", fila, request);
    }
}