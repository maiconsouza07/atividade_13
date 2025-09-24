package com.example.sistema;

public class Main {

    public static void main(String[] args) {
        // Criando alguns arquivos (Folhas)
        Arquivo foto1 = new Arquivo("foto1.jpg", 512);
        Arquivo foto2 = new Arquivo("logo.png", 128);
        Arquivo foto3 = new Arquivo("wallpaper.bmp", 592);

        // Diretório 'imagens' com arquivos
        Diretorio imagens = new Diretorio("imagens");
        imagens.adicionar(foto1);
        imagens.adicionar(foto2);
        imagens.adicionar(foto3);

        // Diretório 'trabalhos' com arquivos e um subdiretório
        Diretorio trabalhos = new Diretorio("trabalhos");
        Arquivo artigo = new Arquivo("artigo.docx", 210);
        Arquivo slides = new Arquivo("apresentacao.pptx", 125);
        trabalhos.adicionar(artigo);
        trabalhos.adicionar(slides);

        // Raiz 'docs' que contem 'imagens' e 'trabalhos'
        Diretorio raiz = new Diretorio("docs");
        raiz.adicionar(imagens);
        raiz.adicionar(trabalhos);

        // Exemplos de uso
        System.out.printf("Tamanho do arquivo '%s': %d KB%n", foto1.getNome(), foto1.getTamanhoEmKB());
        System.out.printf("Tamanho do diretório '%s': %d KB%n", imagens.getNome(), imagens.getTamanhoEmKB());
        System.out.printf("Tamanho do diretório '%s': %d KB%n", trabalhos.getNome(), trabalhos.getTamanhoEmKB());
        System.out.printf("Tamanho do diretório '%s' (raiz): %d KB%n", raiz.getNome(), raiz.getTamanhoEmKB());
    }
}
