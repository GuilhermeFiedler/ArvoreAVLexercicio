package org.example;

public class ArvoreAVL {

    private NoAVL raiz;

    public NoAVL getRaiz() {
        return raiz;
    }

    private int altura(NoAVL no) {
        if (no == null) {
            return 0;
        }
        return no.altura;
    }

    private int fatorBalanceamento(NoAVL no) {
        if (no == null) {
            return 0;
        }

        int alturaEsq = altura(no.esquerdo);
        int alturaDir = altura(no.direito);

        return alturaEsq - alturaDir;
    }

    private void atualizarAltura(NoAVL no) {
        int alturaEsq = altura(no.esquerdo);
        int alturaDir = altura(no.direito);

        if (alturaEsq > alturaDir) {
            no.altura = alturaEsq + 1;
        } else {
            no.altura = alturaDir + 1;
        }
    }

    private NoAVL rotacaoDireita(NoAVL y) {

        NoAVL x = y.esquerdo;
        NoAVL t2 = x.direito;

        x.direito = y;
        y.esquerdo = t2;

        atualizarAltura(y);
        atualizarAltura(x);

        return x;
    }

    private NoAVL rotacaoEsquerda(NoAVL x) {

        NoAVL y = x.direito;
        NoAVL t2 = y.esquerdo;

        y.esquerdo = x;
        x.direito = t2;

        atualizarAltura(x);
        atualizarAltura(y);

        return y;
    }

    private NoAVL balancear(NoAVL no) {

        int fb = fatorBalanceamento(no);

        if (fb > 1) {

            int fbEsq = fatorBalanceamento(no.esquerdo);

            if (fbEsq >= 0) {
                return rotacaoDireita(no);
            } else {
                no.esquerdo = rotacaoEsquerda(no.esquerdo);
                return rotacaoDireita(no);
            }
        }

        if (fb < -1) {

            int fbDir = fatorBalanceamento(no.direito);

            if (fbDir <= 0) {
                return rotacaoEsquerda(no);
            } else {
                no.direito = rotacaoDireita(no.direito);
                return rotacaoEsquerda(no);
            }
        }

        return no;
    }

    public void inserir(int valor) {
        raiz = inserir(raiz, valor);
    }

    private NoAVL inserir(NoAVL no, int valor) {

        if (no == null) {
            NoAVL novo = new NoAVL(valor);
            return novo;
        }

        if (valor < no.valor) {
            no.esquerdo = inserir(no.esquerdo, valor);
        } else if (valor > no.valor) {
            no.direito = inserir(no.direito, valor);
        } else {
            return no;
        }

        atualizarAltura(no);

        NoAVL resultado = balancear(no);

        return resultado;
    }

    public boolean buscar(int valor) {
        return buscar(raiz, valor);
    }

    private boolean buscar(NoAVL no, int valor) {

        if (no == null) {
            return false;
        }

        if (valor == no.valor) {
            return true;
        }

        if (valor < no.valor) {
            return buscar(no.esquerdo, valor);
        } else {
            return buscar(no.direito, valor);
        }
    }

    public void remover(int valor) {
        raiz = remover(raiz, valor);
    }

    private NoAVL remover(NoAVL no, int valor) {

        if (no == null) {
            return null;
        }

        if (valor < no.valor) {
            no.esquerdo = remover(no.esquerdo, valor);
        } else if (valor > no.valor) {
            no.direito = remover(no.direito, valor);
        } else {

            if (no.esquerdo == null && no.direito == null) {
                return null;
            } else if (no.esquerdo == null) {
                return no.direito;
            } else if (no.direito == null) {
                return no.esquerdo;
            } else {
                NoAVL sucessor = menorValor(no.direito);
                no.valor = sucessor.valor;
                no.direito = remover(no.direito, sucessor.valor);
            }
        }

        atualizarAltura(no);

        return balancear(no);
    }

    private NoAVL menorValor(NoAVL no) {
        NoAVL atual = no;

        while (atual.esquerdo != null) {
            atual = atual.esquerdo;
        }

        return atual;
    }
}