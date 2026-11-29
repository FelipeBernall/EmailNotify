package com.felipe.ms_usuario.service;

import com.felipe.ms_usuario.dto.request.UsuarioRequest;
import com.felipe.ms_usuario.dto.response.UsuarioResponse;
import com.felipe.ms_usuario.entity.Usuario;
import com.felipe.ms_usuario.exception.EmailJaCadastradoException;
import com.felipe.ms_usuario.mapper.UsuarioMapper;
import com.felipe.ms_usuario.producer.EmailProducer;
import com.felipe.ms_usuario.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository repository;
    private final UsuarioMapper mapper;
    private final EmailProducer producer;

    public List<UsuarioResponse> listarUsuarios() {
        List<Usuario> usuarios = repository.findAll();
        return usuarios.stream()
                .map(mapper::toResponse)
                .toList();
    }

    public UsuarioResponse cadastrarUsuario(UsuarioRequest request){

        if (repository.existsByEmail(request.email())) {
            throw new EmailJaCadastradoException("Email já cadastrado");
        }

        Usuario usuario = mapper.toEntity(request);
        Usuario usuarioSalvo = repository.save(usuario);

        producer.publicarMensagem(usuarioSalvo);

        return mapper.toResponse(usuarioSalvo);
    }

}
