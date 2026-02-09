package com.ecommerce.identity.mapper;

import org.mapstruct.Mapper;

import com.ecommerce.identity.dto.request.PermissionRequest;
import com.ecommerce.identity.dto.response.PermissionResponse;
import com.ecommerce.identity.entity.Permission;

@Mapper(componentModel = "spring")
public interface PermissionMapper {
    Permission toPermission(PermissionRequest request);

    PermissionResponse toPermissionResponse(Permission permission);
}
