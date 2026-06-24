package com.re.models.services.impl;

import com.re.exceptions.HttpNotFoundException;
import com.re.models.constants.RoleName;
import com.re.models.entities.Role;
import com.re.models.repositories.IRoleRepository;
import com.re.models.services.IRoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements IRoleService {
    private final IRoleRepository roleRepository;

    @Override
    public Role findByRoleName(RoleName roleName) {
        return roleRepository.findByRoleName(roleName).orElseThrow(() -> new HttpNotFoundException("role: " + roleName + " not found"));
    }
}