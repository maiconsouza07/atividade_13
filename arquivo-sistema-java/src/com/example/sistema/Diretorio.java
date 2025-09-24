package com.example.sistema;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Classe Contêiner (Composite).
 */
public class Diretorio implements ElementoSistemaArquivos {

    private final String nome;
    private final List<ElementoSistemaArquivos> elementos = new ArrayList<>();

    public Diretorio(String nome) {
        this.nome = nome;
    }

    public void adicionar(ElementoSistemaArquivos elemento) {
        if (elemento == null) {
            throw new IllegalArgumentException("elemento não pode ser nulo");
        }
        elementos.add(elemento);
    }

    public void remover(ElementoSistemaArquivos elemento) {
        elementos.remove(elemento);
    }

    public List<ElementoSistemaArquivos> getElementos() {
        return Collections.unmodifiableList(elementos);
    }

    @Override
    public int getTamanhoEmKB() {
        int total = 0;
        for (ElementoSistemaArquivos e : elementos) {
            total += e.getTamanhoEmKB();
        }
        return total;
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return String.format("Diretorio(nome='%s', elementos=%d)", nome, elementos.size());
    }
}
