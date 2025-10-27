package com.example.spagts_be.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.spagts_be.entity.Module;


public interface ModuleRepository extends JpaRepository<Module, Long> {

}
