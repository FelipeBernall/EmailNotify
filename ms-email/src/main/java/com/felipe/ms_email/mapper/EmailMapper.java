package com.felipe.ms_email.mapper;

import com.felipe.ms_email.dto.request.EmailRequest;
import com.felipe.ms_email.entity.Email;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EmailMapper {

    Email toEntity(EmailRequest request);

}
