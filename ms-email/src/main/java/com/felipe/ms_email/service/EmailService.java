package com.felipe.ms_email.service;

import com.felipe.ms_email.dto.request.EmailRequest;
import com.felipe.ms_email.entity.Email;
import com.felipe.ms_email.enums.EmailStatus;
import com.felipe.ms_email.mapper.EmailMapper;
import com.felipe.ms_email.repository.EmailRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmailService {

    private final EmailRepository repository;
    private final EmailMapper mapper;
    private final JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String emailRemetente;

    public void enviarEmail(EmailRequest request) {

        Email email = mapper.toEntity(request);
        email.setEmailRemetente(emailRemetente);

        try {
            SimpleMailMessage mensagem = new SimpleMailMessage();

            mensagem.setFrom(email.getEmailRemetente());
            mensagem.setTo(email.getEmailDestinatario());
            mensagem.setSubject(email.getAssunto());
            mensagem.setText(email.getCorpo());

            mailSender.send(mensagem);

            email.setStatus(EmailStatus.ENVIADO);
            email.setDataEnvio(LocalDateTime.now());
            log.info("E-mail enviado com sucesso.");

        } catch (MailException e) {
            email.setStatus(EmailStatus.FALHOU);
            log.error("Falha ao enviar e-mail", e);
        }

        repository.save(email);

    }

}
