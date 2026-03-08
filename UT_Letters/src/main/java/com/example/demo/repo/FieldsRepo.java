package com.example.demo.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.Fields;
@Repository
public interface FieldsRepo extends JpaRepository<Fields, Integer> {

	//List<Fields> findByLetterId();

	List<Fields> findAllByLetterId(int id);

}
