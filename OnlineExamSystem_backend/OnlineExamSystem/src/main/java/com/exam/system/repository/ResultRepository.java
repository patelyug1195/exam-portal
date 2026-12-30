package com.exam.system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.exam.system.entity.Result;

@Repository
public interface ResultRepository extends JpaRepository<Result, Integer>{

}
