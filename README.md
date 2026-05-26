# Padrão de Projeto Flyweight

Projeto desenvolvido para a disciplina de **Arquitetura e Projeto de Software**.

Este projeto demonstra a implementação do padrão estrutural **Flyweight**, que tem como objetivo usar compartilhamento para suportar eficientemente um grande número de objetos de granularidade fina, reduzindo o uso de memória.

O padrão foi aplicado para modelar os **produtos de uma loja**. Vários produtos podem pertencer à mesma categoria — em vez de criar um novo objeto `Categoria` para cada produto, a `CategoriaFactory` reutiliza instâncias já criadas, compartilhando-as entre todos os produtos da mesma categoria.

## Diagrama de Classes:

<img width="1987" height="1179" alt="Image" src="https://github.com/user-attachments/assets/9eb10c1b-13c5-4649-953d-541180105220" />

## Estrutura

| Classe | Papel |
|---|---|
| `Categoria` | Flyweight — objeto compartilhado entre produtos |
| `CategoriaFactory` | Fábrica do Flyweight — gerencia o pool de categorias via `HashMap` |
| `Produto` | Contexto — usa a categoria compartilhada |
| `Loja` | Cliente — cadastra produtos via fábrica |

## Funcionamento

A `CategoriaFactory` mantém um `HashMap` de categorias já criadas. Ao adicionar um produto, a `Loja` solicita a categoria à fábrica — se já existir, reutiliza a mesma instância; se não, cria uma nova:

- 3 produtos "Informatica" → apenas 1 objeto `Categoria` criado
- 1 produto "Moveis" → 1 novo objeto `Categoria` criado
- Total: 4 produtos, mas apenas 2 objetos `Categoria` na memória

## Vantagens

- Reduz significativamente o uso de memória com muitos objetos similares
- O pool de objetos é gerenciado automaticamente pela fábrica
- Transparente para o cliente — ele não precisa saber do compartilhamento
- Segue o princípio da Responsabilidade Única

## Como executar

Abrir o projeto no IntelliJ como um projeto Maven e executar os testes localizados em:

- `LojaTest`
