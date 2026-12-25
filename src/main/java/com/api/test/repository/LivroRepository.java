package com.api.test.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.api.test.entity.Livro;

@Repository
public interface LivroRepository extends JpaRepository<Livro, Long> {

}
