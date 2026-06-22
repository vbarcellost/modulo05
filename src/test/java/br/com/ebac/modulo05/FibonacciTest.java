package br.com.ebac.modulo05;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FibonacciTest {

    private final Fibonacci fibonacci = new Fibonacci();

    @Test
    void deveRetornarZeroParaPosicaoZero() {
        assertEquals(0, fibonacci.calcular(0));
    }

    @Test
    void deveRetornarUmParaPosicaoUm() {
        assertEquals(1, fibonacci.calcular(1));
    }

    @Test
    void deveCalcularUmaPosicaoDaSequencia() {
        assertEquals(8, fibonacci.calcular(6));
    }

    @Test
    void deveCalcularOutraPosicaoDaSequencia() {
        assertEquals(55, fibonacci.calcular(10));
    }

    @Test
    void deveLancarExcecaoParaPosicaoNegativa() {
        assertThrows(IllegalArgumentException.class, () -> fibonacci.calcular(-1));
    }
}
