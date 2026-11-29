package com.felipe.ms_email.entity;

import com.felipe.ms_email.enums.EmailStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "emails")
public class Email {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID idEmail;

    private UUID idUsuario;

    private String emailRemetente;

    private String emailDestinatario;

    private String assunto;

    @Column(columnDefinition = "TEXT")
    private String corpo;

    private LocalDateTime dataEnvio;

    @Enumerated(EnumType.STRING)
    private EmailStatus status;
}
