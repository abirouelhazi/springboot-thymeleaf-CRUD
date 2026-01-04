package com.example.ProjetThymeleaf.service;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ProjetThymeleaf.model.Personne;

public interface servicePersonne extends JpaRepository<Personne, Long> {
	

}
