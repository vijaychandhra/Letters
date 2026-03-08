package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.Letter;
import java.util.List;


@Repository
public interface LetterRepo extends JpaRepository<Letter, Integer> {
	
//	List<Letter> findByLetterName(String name);
	List<Letter> findAllByLetterName(String letterName);
	List<Letter> findByLetterName(String letterName);

}
