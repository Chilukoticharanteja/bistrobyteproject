package com.klu.springmvc.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.klu.springmvc.model.Menu;

@Repository
public interface MenuRepository extends JpaRepository<Menu, Long> {

}