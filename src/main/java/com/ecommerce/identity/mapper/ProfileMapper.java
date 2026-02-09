package com.ecommerce.identity.mapper;

import org.mapstruct.Mapper;

import com.ecommerce.identity.dto.request.ProfileCreationRequest;
import com.ecommerce.identity.dto.request.UserCreationRequest;

@Mapper(componentModel = "spring")
public interface ProfileMapper {
    ProfileCreationRequest toProfileCreationRequest(UserCreationRequest request);
}
