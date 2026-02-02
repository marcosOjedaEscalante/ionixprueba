package com.ionix.prueba.infrastructure.adapters.out.persistence.mapper;

import org.mapstruct.Mapper;

import com.ionix.prueba.domain.model.user.User;
import com.ionix.prueba.infrastructure.adapters.out.persistence.UserEntity;

@Mapper(componentModel = "spring")
public interface UserPersistenceMapper {

    User toDomain(UserEntity entity);

    UserEntity toEntity(User user);
    
}
