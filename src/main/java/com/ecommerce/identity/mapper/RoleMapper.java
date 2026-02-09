package com.ecommerce.identity.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.ecommerce.identity.dto.request.RoleRequest;
import com.ecommerce.identity.dto.response.RoleResponse;
import com.ecommerce.identity.entity.Role;

@Mapper(componentModel = "spring")
public interface RoleMapper {
    @Mapping(target = "permissions", ignore = true)
    Role toRole(RoleRequest request);

    RoleResponse toRoleResponse(Role role);
}
