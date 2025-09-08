package com.emmanuelanene.BukaExpress.role.services;

import com.emmanuelanene.BukaExpress.response.Response;
import com.emmanuelanene.BukaExpress.role.dtos.RoleDTO;

import java.util.List;

public interface RoleService {
    Response<RoleDTO> createRole(RoleDTO roleDTO);

    Response<RoleDTO> updateRole(RoleDTO roleDTO);

    Response<List<RoleDTO>> getAllRoles();

    Response<?> deleteRole(Long id);
}
