package com.store.pulse_pos_backend.repository;

import com.store.pulse_pos_backend.Entity.CategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CategoryRepo extends JpaRepository<CategoryEntity,Long> {
    Optional<CategoryEntity> findByCategoryId(String id);
}
