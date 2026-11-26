package com.felipe.ms_usuario.mapper;

import com.felipe.ms_usuario.dto.request.UsuarioRequest;
import com.felipe.ms_usuario.dto.response.UsuarioResponse;
import com.felipe.ms_usuario.entity.Usuario;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {

    Usuario toEntity(UsuarioRequest request);

    UsuarioResponse toResponse(Usuario usuario);
}
