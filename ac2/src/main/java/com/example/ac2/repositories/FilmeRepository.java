package com.example.ac2.repositories;

import com.example.ac2.models.Filme;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;



public interface FilmeRepository extends JpaRepository<Filme, Long> {
    //GreaterThan = maior que
    //LessThanEqual = menor ou igual
    //StartingWith = começa com
    
    List<Filme> findByDuracaoGreaterThan(Integer duracao); 
    List<Filme> findByDuracaoLessThanEqual(Integer duracao);
    List<Filme> findByTituloStartingWith(String titulo);

    

}