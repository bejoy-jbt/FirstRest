package com.example.firstrestservice.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.firstrestservice.entities.TransanctionEntity;

@Repository
public interface TransanctionDAO extends JpaRepository<TransanctionEntity, Integer>{

}
