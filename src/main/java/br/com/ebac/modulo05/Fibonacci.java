package br.com.ebac.modulo05;

/**
 * Calcula números da sequência de Fibonacci de forma recursiva.
 */
public class Fibonacci {

    /**
     * Calcula o valor da sequência na posição informada.
     *
     * @param numero posição desejada na sequência
     * @return valor encontrado na posição
     * @throws IllegalArgumentException quando a posição for negativa
     */
    public int calcular(int numero) {
        if (numero < 0) {
            throw new IllegalArgumentException("O número não pode ser negativo.");
        }

        if (numero == 0) {
            return 0;
        }

        if (numero == 1) {
            return 1;
        }

        return calcular(numero - 1) + calcular(numero - 2);
    }
}
