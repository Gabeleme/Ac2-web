package com.example.ac2.models;

import jakarta.persistence.Entity;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.CascadeType;
import java.util.List;

@Entity // Indica que essa classe é uma entidade JPA
@Data // Gera getters, setters, toString, equals e hashCode automaticamente
@NoArgsConstructor // Gera um construtor sem argumentos
@AllArgsConstructor // Gera um construtor com todos os argumentos
@Builder // Implementa o padrão de projeto Builder para facilitar a criação de objetos

public class Diretor {
    @Id // Indica que esse campo é a chave primária da entidade
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Indica que o valor do ID será gerado automaticamente

    private Long id;

    private String nome;

    // OneToMany = um diretor pode ter muitos filmes
    @OneToMany(mappedBy = "diretor", cascade = CascadeType.ALL)
    private List<Filme> filmes;

    @Override
    public String toString() {
        return "Diretor{id=" + id + ", nome='" + nome + "'}";
    }
}
