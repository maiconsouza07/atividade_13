package com.example.sistema;

/**
 * Classe Folha (Leaf) do Composite.
 */
public class Arquivo implements ElementoSistemaArquivos {

    private final String nome;
    private final int tamanhoEmKB;

    public Arquivo(String nome, int tamanhoEmKB) {
        if (tamanhoEmKB < 0) {
            throw new IllegalArgumentException("tamanhoEmKB não pode ser negativo");
        }
        this.nome = nome;
        this.tamanhoEmKB = tamanhoEmKB;
    }

    @Override
    public int getTamanhoEmKB() {
        return tamanhoEmKB;
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return String.format("Arquivo(nome='%s', tamanho=%d KB)", nome, tamanhoEmKB);
    }
}
