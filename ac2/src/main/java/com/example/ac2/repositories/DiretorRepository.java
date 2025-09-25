package com.example.ac2.repositories;

import com.example.ac2.models.Diretor;
import java.util.Optional;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface DiretorRepository extends JpaRepository<Diretor, Long> {

    //StartingWith = começa com
    List<Diretor> findByNomeStartingWith(String nome);

    //Seleciona um diretor e os filmes associados a ele
    //letf join fetch = busca os filmes associados ao diretor
    @Query("SELECT diretor FROM Diretor diretor LEFT JOIN FETCH diretor.filmes WHERE diretor.id = :id")
    //findByIdWithFilmes = busca um diretor pelo id com os filmes associados

    //optional = pode ou não encontrar o diretor
    Optional<Diretor> findByIdWithFilmes(Long id);
} 