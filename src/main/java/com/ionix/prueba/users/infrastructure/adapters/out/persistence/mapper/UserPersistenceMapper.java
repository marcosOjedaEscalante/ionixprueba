package com.ionix.prueba.users.infrastructure.adapters.out.persistence.mapper;

import org.mapstruct.Mapper;

import com.ionix.prueba.users.infrastructure.adapters.out.persistence.UserEntity;
import com.ionix.prueba.users.domain.model.user.User;

@Mapper(componentModel = "spring")
public interface UserPersistenceMapper {

    User toDomain(UserEntity entity);

    UserEntity toEntity(User user);
    
}
