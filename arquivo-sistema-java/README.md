# Sistema de Arquivos (Composite) — Java

Projeto simples para rodar no **VSCode** (ou via terminal) implementando o padrão **Composite**.

## Estrutura
- Interface `ElementoSistemaArquivos` com o método `int getTamanhoEmKB()`.
- Classe **Arquivo** (Folha/Leaf): possui `nome` e `tamanhoEmKB`.
- Classe **Diretorio** (Contêiner/Composite): possui `nome` e `List<ElementoSistemaArquivos> elementos`, com métodos `adicionar` e `remover`. O método `getTamanhoEmKB()` soma recursivamente os tamanhos dos elementos.

## Como rodar (Terminal)
```bash
# dentro da pasta do projeto
# compilar
javac -d out $(find src -name "*.java")

# executar
java -cp out com.example.sistema.Main
```

## Como rodar no VSCode
1. Abra a pasta do projeto no VSCode.
2. Instale a extensão **Extension Pack for Java** (Microsoft).
3. Abra `Main.java` e clique em **Run** ▶️, ou use `Run > Run Without Debugging`.

Saída esperada (exemplo):
```
Tamanho do arquivo 'foto1.jpg': 512 KB
Tamanho do diretório 'imagens': 1232 KB
Tamanho do diretório 'trabalhos': 335 KB
Tamanho do diretório 'docs' (raiz): 1917 KB
```
