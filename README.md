<p align="center">
  <img src="https://raw.githubusercontent.com/devicons/devicon/master/icons/java/java-original.svg" alt="Java Icon" height="40" width="40">
  <img src="https://cdn.jsdelivr.net/gh/devicons/devicon/icons/vim/vim-original.svg" alt="Vim Icon" height="40" width="40">
</p>

# Estrutura de Dados - Lista 3

## 🗓️ Lista 3

Recursividade

## 💻 Exercício 3

Crie uma função recursiva que exiba o resultado da inversão de uma cadeia de caracteres (Ex.: entrada = teste ; saída = etset):
**Deve se utilizar a função SUBSTRING da Java**

O código deve trazer como comentários:
- A condição de parada
- Como escrever a função para o termo n em função do termo
```java
  string.substring(posicao): ret String
  /* 
  Retorna uma subcadeia da string oiginal, contando de "posição" até o último caractere da cadeia (tamanho da cadeia - 1).
  
  Exemplos:
    "unhappy".substring(2) returns "happy"
    "Harbinson".substring(3) returns "bison"
    "emptiness".substring(9) returns "" (an empty string)
  */
```
```java
  string.substring(posInicial, posFinal): ret String
  /* 
  Retorna uma subcadeia da string oiginal, contando de "posInicial" até o "posFinal".
  posFinal está limitada ao último caracter da cadeia (tamanho da cadeia - 1).
  
  Exemplos:
    "hamburger".substring(4,8) returns "urge"
    "smiles".substring(1,5) returns "mile"
  */
```
## Como Executar

1. Compile o arquivo `.java` usando o terminal.
2. Execute a classe view.Main.

---
