package br.com.ebac.modulo05;

/**
 * Calculadora responsável por realizar operações matemáticas básicas
 * com números inteiros.
 */
public class Calculadora {

    /**
     * Soma dois números inteiros.
     *
     * @param a primeiro número
     * @param b segundo número
     * @return resultado da soma
     */
    public int adicionar(int a, int b) {
        return a + b;
    }

    /**
     * Subtrai o segundo número do primeiro.
     *
     * @param a número do qual será feita a subtração
     * @param b número que será subtraído
     * @return resultado da subtração
     */
    public int subtrair(int a, int b) {
        return a - b;
    }

    /**
     * Multiplica dois números inteiros.
     *
     * @param a primeiro número
     * @param b segundo número
     * @return resultado da multiplicação
     */
    public int multiplicar(int a, int b) {
        return a * b;
    }

    /**
     * Divide o primeiro número pelo segundo.
     *
     * @param a número que será dividido
     * @param b número divisor
     * @return resultado inteiro da divisão
     * @throws ArithmeticException quando o divisor for zero
     */
    public int dividir(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Não é possível dividir por zero.");
        }

        return a / b;
    }
}
