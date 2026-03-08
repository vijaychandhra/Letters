package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.Derived;
@Repository
public interface Derivedrepo extends JpaRepository<Derived, Integer> {

}
