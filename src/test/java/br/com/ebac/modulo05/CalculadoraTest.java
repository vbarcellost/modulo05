package br.com.ebac.modulo05;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculadoraTest {

    private final Calculadora calculadora = new Calculadora();

    @Test
    void deveAdicionarDoisNumeros() {
        assertEquals(8, calculadora.adicionar(5, 3));
    }

    @Test
    void deveSubtrairDoisNumeros() {
        assertEquals(6, calculadora.subtrair(10, 4));
    }

    @Test
    void deveMultiplicarDoisNumeros() {
        assertEquals(20, calculadora.multiplicar(5, 4));
    }

    @Test
    void deveDividirDoisNumeros() {
        assertEquals(5, calculadora.dividir(10, 2));
    }

    @Test
    void deveRetornarAParteInteiraDaDivisao() {
        assertEquals(3, calculadora.dividir(7, 2));
    }

    @Test
    void deveLancarExcecaoAoDividirPorZero() {
        ArithmeticException excecao = assertThrows(
                ArithmeticException.class,
                () -> calculadora.dividir(10, 0)
        );

        assertEquals("Não é possível dividir por zero.", excecao.getMessage());
    }
}
