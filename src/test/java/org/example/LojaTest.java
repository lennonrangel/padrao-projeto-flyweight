package org.example;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class LojaTest {

    @Test
    void deveRetornarProdutos() {
        Loja loja = new Loja();
        loja.adicionarProduto("Notebook Dell", "Informatica", "Produtos de tecnologia");
        loja.adicionarProduto("Mouse Logitech", "Informatica", "Produtos de tecnologia");
        loja.adicionarProduto("Teclado Mecanico", "Informatica", "Produtos de tecnologia");
        loja.adicionarProduto("Cadeira Gamer", "Moveis", "Moveis e decoracao");

        List<String> saida = Arrays.asList(
                "Produto{nome='Notebook Dell', categoria='Informatica', descricao='Produtos de tecnologia'}",
                "Produto{nome='Mouse Logitech', categoria='Informatica', descricao='Produtos de tecnologia'}",
                "Produto{nome='Teclado Mecanico', categoria='Informatica', descricao='Produtos de tecnologia'}",
                "Produto{nome='Cadeira Gamer', categoria='Moveis', descricao='Moveis e decoracao'}"
        );

        assertEquals(saida, loja.obterProdutos());
    }

    @Test
    void deveRetornarTotalCategorias() {
        Loja loja = new Loja();
        loja.adicionarProduto("Notebook Dell", "Informatica", "Produtos de tecnologia");
        loja.adicionarProduto("Mouse Logitech", "Informatica", "Produtos de tecnologia");
        loja.adicionarProduto("Teclado Mecanico", "Informatica", "Produtos de tecnologia");
        loja.adicionarProduto("Cadeira Gamer", "Moveis", "Moveis e decoracao");

        assertEquals(2, CategoriaFactory.getTotalCategorias());
    }
}
