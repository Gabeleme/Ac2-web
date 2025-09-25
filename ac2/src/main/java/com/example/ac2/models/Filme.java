package com.example.ac2.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

@Entity // Indica que essa classe é uma entidade JPA
@Data // Gera getters, setters, toString, equals e hashCode automaticamente
@NoArgsConstructor // Gera um construtor sem argumentos
@AllArgsConstructor // Gera um construtor com todos os argumentos
@Builder // Implementa o padrão de projeto Builder para facilitar a criação de objetos

public class Filme {
    @Id // Indica que esse campo é a chave primária da entidade
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Indica que o valor do ID será gerado automaticamente

    private Long id;

    private String titulo;

    private Integer duracao;

    @ManyToOne // Muitos filmes podem ter um diretor
    @JoinColumn(name = "diretor_id")
    private Diretor diretor;
}
