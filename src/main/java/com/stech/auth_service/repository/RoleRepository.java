package com.stech.auth_service.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.stech.auth_service.model.Role;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Role findByName(String name);
}
