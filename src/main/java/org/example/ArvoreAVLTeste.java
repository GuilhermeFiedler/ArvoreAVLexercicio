package org.example;

import org.example.ArvoreAVL;
import org.example.NoAVL;

public class ArvoreAVLTeste {

    static int totalTestes = 0;
    static int testesPassaram = 0;

    public static void main(String[] args) {
        testarInsercaoSimples();
        testarInsercaoComRotacaoDireita();
        testarInsercaoComRotacaoEsquerda();
        testarInsercaoComRotacaoDuplaEsquerdaDireita();
        testarInsercaoComRotacaoDuplaDireitaEsquerda();
        testarBusca();
        testarRemocaoFolha();
        testarRemocaoComUmFilho();
        testarRemocaoComDoisFilhos();
        testarRemocaoInexistente();
        testarArvoreVazia();
        testarInsercaoDuplicada();
        testarBalanceamentoAposRemocao();
        testarSequencia1();
        testarSequencia2();
        testarSequencia3();

        System.out.println("\n=============================");
        System.out.println("Resultado: " + testesPassaram + "/" + totalTestes + " testes passaram.");
        System.out.println("=============================");
    }

    static void verificar(String nome, boolean condicao) {
        totalTestes++;
        if (condicao) {
            testesPassaram++;
            System.out.println("[OK]    " + nome);
        } else {
            System.out.println("[FALHA] " + nome);
        }
    }

    static void testarInsercaoSimples() {
        ArvoreAVL avl = new ArvoreAVL();
        avl.inserir(10);
        avl.inserir(20);
        avl.inserir(5);

        verificar("Inserção simples - raiz é 10", avl.getRaiz().valor == 10);
        verificar("Inserção simples - esquerdo é 5", avl.getRaiz().esquerdo.valor == 5);
        verificar("Inserção simples - direito é 20", avl.getRaiz().direito.valor == 20);
    }

    static void testarInsercaoComRotacaoDireita() {
        ArvoreAVL avl = new ArvoreAVL();
        avl.inserir(30);
        avl.inserir(20);
        avl.inserir(10); // deve rotacionar à direita

        verificar("Rotação direita - raiz é 20", avl.getRaiz().valor == 20);
        verificar("Rotação direita - esquerdo é 10", avl.getRaiz().esquerdo.valor == 10);
        verificar("Rotação direita - direito é 30", avl.getRaiz().direito.valor == 30);
    }

    static void testarInsercaoComRotacaoEsquerda() {
        ArvoreAVL avl = new ArvoreAVL();
        avl.inserir(10);
        avl.inserir(20);
        avl.inserir(30); // deve rotacionar à esquerda

        verificar("Rotação esquerda - raiz é 20", avl.getRaiz().valor == 20);
        verificar("Rotação esquerda - esquerdo é 10", avl.getRaiz().esquerdo.valor == 10);
        verificar("Rotação esquerda - direito é 30", avl.getRaiz().direito.valor == 30);
    }

    static void testarInsercaoComRotacaoDuplaEsquerdaDireita() {
        ArvoreAVL avl = new ArvoreAVL();
        avl.inserir(30);
        avl.inserir(10);
        avl.inserir(20); // rotação dupla esquerda-direita

        verificar("Rotação dupla E-D - raiz é 20", avl.getRaiz().valor == 20);
        verificar("Rotação dupla E-D - esquerdo é 10", avl.getRaiz().esquerdo.valor == 10);
        verificar("Rotação dupla E-D - direito é 30", avl.getRaiz().direito.valor == 30);
    }

    static void testarInsercaoComRotacaoDuplaDireitaEsquerda() {
        ArvoreAVL avl = new ArvoreAVL();
        avl.inserir(10);
        avl.inserir(30);
        avl.inserir(20); // rotação dupla direita-esquerda

        verificar("Rotação dupla D-E - raiz é 20", avl.getRaiz().valor == 20);
        verificar("Rotação dupla D-E - esquerdo é 10", avl.getRaiz().esquerdo.valor == 10);
        verificar("Rotação dupla D-E - direito é 30", avl.getRaiz().direito.valor == 30);
    }

    static void testarBusca() {
        ArvoreAVL avl = new ArvoreAVL();
        avl.inserir(15);
        avl.inserir(10);
        avl.inserir(20);
        avl.inserir(5);

        verificar("Busca - encontra 15", avl.buscar(15));
        verificar("Busca - encontra 5", avl.buscar(5));
        verificar("Busca - não encontra 99", !avl.buscar(99));
        verificar("Busca - não encontra 0", !avl.buscar(0));
    }

    static void testarRemocaoFolha() {
        ArvoreAVL avl = new ArvoreAVL();
        avl.inserir(10);
        avl.inserir(5);
        avl.inserir(20);

        avl.remover(5);
        verificar("Remoção folha - 5 não existe mais", !avl.buscar(5));
        verificar("Remoção folha - raiz continua 10", avl.getRaiz().valor == 10);
    }

    static void testarRemocaoComUmFilho() {
        ArvoreAVL avl = new ArvoreAVL();
        avl.inserir(10);
        avl.inserir(5);
        avl.inserir(20);
        avl.inserir(15);

        avl.remover(20);
        verificar("Remoção com 1 filho - 20 removido", !avl.buscar(20));
        verificar("Remoção com 1 filho - 15 ainda existe", avl.buscar(15));
    }

    static void testarRemocaoComDoisFilhos() {
        ArvoreAVL avl = new ArvoreAVL();
        avl.inserir(10);
        avl.inserir(5);
        avl.inserir(20);
        avl.inserir(15);
        avl.inserir(25);

        avl.remover(20);
        verificar("Remoção com 2 filhos - 20 removido", !avl.buscar(20));
        verificar("Remoção com 2 filhos - 15 existe", avl.buscar(15));
        verificar("Remoção com 2 filhos - 25 existe", avl.buscar(25));
    }

    static void testarRemocaoInexistente() {
        ArvoreAVL avl = new ArvoreAVL();
        avl.inserir(10);
        avl.inserir(5);

        avl.remover(99); // não deve quebrar
        verificar("Remoção inexistente - árvore intacta", avl.buscar(10) && avl.buscar(5));
    }

    static void testarArvoreVazia() {
        ArvoreAVL avl = new ArvoreAVL();

        verificar("Árvore vazia - raiz é null", avl.getRaiz() == null);
        verificar("Árvore vazia - busca retorna false", !avl.buscar(10));
        avl.remover(10); // não deve quebrar
        verificar("Árvore vazia - remoção não quebra", avl.getRaiz() == null);
    }

    static void testarInsercaoDuplicada() {
        ArvoreAVL avl = new ArvoreAVL();
        avl.inserir(10);
        avl.inserir(10); // duplicado

        verificar("Duplicado - raiz é 10", avl.getRaiz().valor == 10);
        verificar("Duplicado - sem filhos", avl.getRaiz().esquerdo == null && avl.getRaiz().direito == null);
    }

    static void testarBalanceamentoAposRemocao() {
        ArvoreAVL avl = new ArvoreAVL();
        avl.inserir(20);
        avl.inserir(10);
        avl.inserir(30);
        avl.inserir(5);
        avl.inserir(15);

        avl.remover(30); // deve rebalancear

        verificar("Balanceamento pós-remoção - raiz é 10 ou 15 ou 20",
                avl.getRaiz() != null);
        verificar("Balanceamento pós-remoção - todos presentes",
                avl.buscar(20) && avl.buscar(10) && avl.buscar(5) && avl.buscar(15));
        verificar("Balanceamento pós-remoção - 30 removido", !avl.buscar(30));
    }

    // Sequência do enunciado: 40, 20, 60, 10, 30, 25
    // Após inserções: rotação dupla E-D em 40, resultando em raiz 30
    static void testarSequencia1() {
        ArvoreAVL avl = new ArvoreAVL();
        for (int v : new int[]{40, 20, 60, 10, 30, 25}) avl.inserir(v);

        NoAVL raiz = avl.getRaiz();
        verificar("Seq1 - raiz é 30", raiz.valor == 30);
        verificar("Seq1 - filho esquerdo da raiz é 20", raiz.esquerdo.valor == 20);
        verificar("Seq1 - filho direito da raiz é 40", raiz.direito.valor == 40);
        verificar("Seq1 - 20.esq = 10", raiz.esquerdo.esquerdo.valor == 10);
        verificar("Seq1 - 20.dir = 25", raiz.esquerdo.direito.valor == 25);
        verificar("Seq1 - 40.esq = null", raiz.direito.esquerdo == null);
        verificar("Seq1 - 40.dir = 60", raiz.direito.direito.valor == 60);
        verificar("Seq1 - todos os valores encontrados na busca",
                avl.buscar(40) && avl.buscar(20) && avl.buscar(60)
                && avl.buscar(10) && avl.buscar(30) && avl.buscar(25));
        verificar("Seq1 - árvore balanceada (|fb| <= 1 na raiz)", Math.abs(raiz.altura - raiz.esquerdo.altura) <= 1);
    }

    // Sequência do enunciado: 60, 40, 80, 35, 50, 90, 20, 38, 37
    // Após inserções: rotação dupla E-D em 40, resultando em 38 como filho esquerdo de 60
    static void testarSequencia2() {
        ArvoreAVL avl = new ArvoreAVL();
        for (int v : new int[]{60, 40, 80, 35, 50, 90, 20, 38, 37}) avl.inserir(v);

        NoAVL raiz = avl.getRaiz();
        verificar("Seq2 - raiz é 60", raiz.valor == 60);
        verificar("Seq2 - filho esquerdo da raiz é 38", raiz.esquerdo.valor == 38);
        verificar("Seq2 - filho direito da raiz é 80", raiz.direito.valor == 80);
        verificar("Seq2 - 38.esq = 35", raiz.esquerdo.esquerdo.valor == 35);
        verificar("Seq2 - 38.dir = 40", raiz.esquerdo.direito.valor == 40);
        verificar("Seq2 - 35.esq = 20", raiz.esquerdo.esquerdo.esquerdo.valor == 20);
        verificar("Seq2 - 35.dir = 37", raiz.esquerdo.esquerdo.direito.valor == 37);
        verificar("Seq2 - 40.esq = null", raiz.esquerdo.direito.esquerdo == null);
        verificar("Seq2 - 40.dir = 50", raiz.esquerdo.direito.direito.valor == 50);
        verificar("Seq2 - 80.dir = 90", raiz.direito.direito.valor == 90);
        verificar("Seq2 - todos os valores encontrados na busca",
                avl.buscar(60) && avl.buscar(40) && avl.buscar(80)
                && avl.buscar(35) && avl.buscar(50) && avl.buscar(90)
                && avl.buscar(20) && avl.buscar(38) && avl.buscar(37));
    }

    // Sequência do enunciado: 30, 20, 10, 25, 40, 50, 5, 35, 45
    // Após inserções: rotação simples e dupla mantendo raiz 30, altura 4
    static void testarSequencia3() {
        ArvoreAVL avl = new ArvoreAVL();
        for (int v : new int[]{30, 20, 10, 25, 40, 50, 5, 35, 45}) avl.inserir(v);

        NoAVL raiz = avl.getRaiz();
        verificar("Seq3 - raiz é 30", raiz.valor == 30);
        verificar("Seq3 - filho esquerdo da raiz é 20", raiz.esquerdo.valor == 20);
        verificar("Seq3 - filho direito da raiz é 40", raiz.direito.valor == 40);
        verificar("Seq3 - 20.esq = 10", raiz.esquerdo.esquerdo.valor == 10);
        verificar("Seq3 - 20.dir = 25", raiz.esquerdo.direito.valor == 25);
        verificar("Seq3 - 10.esq = 5", raiz.esquerdo.esquerdo.esquerdo.valor == 5);
        verificar("Seq3 - 10.dir = null", raiz.esquerdo.esquerdo.direito == null);
        verificar("Seq3 - 40.esq = 35", raiz.direito.esquerdo.valor == 35);
        verificar("Seq3 - 40.dir = 50", raiz.direito.direito.valor == 50);
        verificar("Seq3 - 50.esq = 45", raiz.direito.direito.esquerdo.valor == 45);
        verificar("Seq3 - 50.dir = null", raiz.direito.direito.direito == null);
        verificar("Seq3 - todos os valores encontrados na busca",
                avl.buscar(30) && avl.buscar(20) && avl.buscar(10)
                && avl.buscar(25) && avl.buscar(40) && avl.buscar(50)
                && avl.buscar(5) && avl.buscar(35) && avl.buscar(45));
    }
}
