package com.example.React_Spring.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.React_Spring.entity.Boot_Entity;

@Repository
public interface Boot_Repository extends JpaRepository<Boot_Entity, Integer>{

}
