package br.com.alura.screenmatch.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosSerie(@JsonAlias("Título") String titulo,
                         @JsonAlias("totalTemporadas") Integer totalTemporadas,
                         @JsonAlias("IDimdb") String avaliacao) {
}
