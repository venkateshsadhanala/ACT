package com.example.ACTApplication.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.ACTApplication.dao.ACTEntity;

@Repository
public interface ACTRepo extends JpaRepository<ACTEntity, Integer> {

}
