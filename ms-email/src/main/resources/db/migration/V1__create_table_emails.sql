CREATE TABLE emails (
    id_email UUID PRIMARY KEY,
    id_usuario UUID,
    email_remetente VARCHAR(255),
    email_destinatario VARCHAR(255),
    assunto VARCHAR(255),
    corpo TEXT,
    data_envio TIMESTAMP,
    status VARCHAR(255)
);