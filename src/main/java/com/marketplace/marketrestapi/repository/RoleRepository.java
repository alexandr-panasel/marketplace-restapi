package com.marketplace.marketrestapi.repository;

import com.marketplace.marketrestapi.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role,Long> {

    Optional<Role> findByName (Role.RoleType name);

}
