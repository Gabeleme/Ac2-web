package com.example.ac2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.ac2.models.Diretor;
import com.example.ac2.models.Filme;
import com.example.ac2.repositories.FilmeRepository;
import com.example.ac2.repositories.DiretorRepository;

@SpringBootApplication
public class Ac2Application {
	@Bean

	public CommandLineRunner init(
			@Autowired FilmeRepository filmeRepository,
			@Autowired DiretorRepository diretorRepository) {
		return args -> {

			Diretor diretor1 = diretorRepository.save(new Diretor(null, "João Pedro", null));
			Diretor diretor2 = diretorRepository.save(new Diretor(null, "Carlos Henrique", null));
			Diretor diretor3 = diretorRepository.save(new Diretor(null, "Gabriela Oliveira", null));
			
			Filme filme1 = filmeRepository.save(new Filme(null, "Homem Aranha Longe de Casa", 128, null));
			Filme filme2 = filmeRepository.save(new Filme(null, "Vingadores Ultimato", 130, diretorRepository.findById(1L).orElse(null)));
			Filme filme3 = filmeRepository.save(new Filme(null, "Capitão America", 126, diretorRepository.findById(1L).orElse(null)));

			

			System.out.println("----------------------------------------------");

			System.out.println("Filmes com duração maior que 129 minutos:");
			filmeRepository.findByDuracaoGreaterThan(129)
					.forEach(System.out::println);

			System.out.println("----------------------------------------------");

			System.out.println("Filmes com duração menor ou igual a 129 minutos:");
			filmeRepository.findByDuracaoLessThanEqual(129)
					.forEach(System.out::println);

			System.out.println("----------------------------------------------");

			System.out.println("Filmes com título começando com 'Homem':");
			filmeRepository.findByTituloStartingWith("Homem")
					.forEach(System.out::println);

			System.out.println("----------------------------------------------");

			System.out.println("Todos os diretores que começam com 'J':");
			diretorRepository.findByNomeStartingWith("J")
					.forEach(System.out::println);

			System.out.println("----------------------------------------------");
			System.out.println("Diretor com id 1 e seus filmes:");
			diretorRepository.findByIdWithFilmes(1L).ifPresent(diretor -> {
				System.out.println(diretor);
				if (diretor.getFilmes() != null) {
					diretor.getFilmes().forEach(System.out::println);
				}
			});

		};
	}

	public static void main(String[] args) {
		SpringApplication.run(Ac2Application.class, args);
	}

}
