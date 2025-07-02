package com.spira.backend.repository;

import com.spira.backend.model.user.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long>, JpaSpecificationExecutor<User> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    // Método para buscar usuários por role com paginação
    @Query("SELECT u FROM User u JOIN u.roles r WHERE r.authority = :authority")
    Page<User> findByRole(@Param("authority") String authority, Pageable pageable);

}
