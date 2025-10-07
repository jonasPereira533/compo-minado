package campoMinado;

import campoMinado.modelo.Tabuleiro;
import campoMinado.visao.TabuleiroConsole;

public class Aplicacao {

    public static void main(String[] args) {

        Tabuleiro tabuleiro = new Tabuleiro(4, 4, 3);
        new TabuleiroConsole(tabuleiro);

    }
}
