package com.re.models.services;

import com.re.models.constants.RoleName;
import com.re.models.entities.Role;

public interface IRoleService {
    Role findByRoleName(RoleName roleName);
}
