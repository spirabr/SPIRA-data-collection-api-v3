package com.spira.backend.service;


import com.spira.backend.model.user.Role;

import java.util.List;

public interface RoleService {
    List<Role> findAllRoles();
}
