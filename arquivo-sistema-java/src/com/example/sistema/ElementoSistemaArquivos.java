package com.example.sistema;

/**
 * Interface comum para Arquivo e Diretorio.
 */
public interface ElementoSistemaArquivos {
    /**
     * @return tamanho total em KB do elemento.
     */
    int getTamanhoEmKB();

    /**
     * @return nome do elemento.
     */
    String getNome();
}
