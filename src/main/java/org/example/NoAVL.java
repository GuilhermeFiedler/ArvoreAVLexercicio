package org.example;

public class NoAVL {

    public int valor;
    int altura;
    public NoAVL esquerdo;
    public NoAVL direito;

    public NoAVL(int valor) {
        this.valor = valor;
        this.altura = 1;
    }
}