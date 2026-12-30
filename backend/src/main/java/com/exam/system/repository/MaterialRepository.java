package com.exam.system.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.exam.system.entity.Material;

@Repository
public interface MaterialRepository extends JpaRepository<Material, Integer> {

    @Query(value = "SELECT m FROM Material m WHERE m.isDeleted = false ORDER BY m.updatedTime DESC")
    public List<Material> findByIsDeletedIsFalse();
}
