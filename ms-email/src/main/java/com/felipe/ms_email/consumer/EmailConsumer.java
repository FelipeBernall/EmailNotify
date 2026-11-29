package com.felipe.ms_email.consumer;

import com.felipe.ms_email.dto.request.EmailRequest;
import com.felipe.ms_email.service.EmailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class EmailConsumer {

    private final EmailService service;

    @RabbitListener(queues = "${spring.rabbitmq.queue}")
    public void consumirMensagem(EmailRequest request) {

                                                                                                                        log.info("Mensagem recebida do RabbitMQ: {}", request.idUsuario());

        service.enviarEmail(request);
    }
}