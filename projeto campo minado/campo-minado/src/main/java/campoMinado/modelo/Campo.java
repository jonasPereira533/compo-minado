package campoMinado.modelo;

import campoMinado.execao.ExplosaoExeption;

import java.util.ArrayList;
import java.util.List;

public class Campo {

    private final int coluna;
    private final int linha;

    private boolean minado;
    private boolean marcado;
    private boolean aberto;

    private List<Campo> vizinhos = new ArrayList<>();

    public Campo(int coluna, int linha){
        this.coluna = coluna;
        this.linha = linha;
    }
    public boolean adicionarVizinhos(Campo vizinho){
        boolean linhaDiferente = linha != vizinho.linha;
        boolean colunaDiferente = coluna != vizinho.coluna;
        boolean diagonal = linhaDiferente && colunaDiferente;

        int deltaLinha = Math.abs(linha - vizinho.linha);
        int deltaColuna = Math.abs(coluna - vizinho.coluna);
        int deltaGeral = deltaColuna + deltaLinha;

        if (deltaGeral == 1 && !diagonal){
            vizinhos.add(vizinho);
            return true;
        } else if (deltaGeral == 2 && diagonal) {
            vizinhos.add(vizinho);
            return true;
        } else {
            return false;
        }
    }
    public void alterarMarcacao(){
        if (!aberto){
            marcado = !marcado;
        }
    }
    public boolean abrir(){
        if (!aberto && !marcado){
            aberto = true;
            if (minado){
                throw new ExplosaoExeption();
            }
            if (vizinhancaSegura()){
                vizinhos.forEach(v -> v.abrir());
            }
            return true;
        }
        else {
            return false;
        }
    }


    public boolean vizinhancaSegura(){
        return vizinhos.stream().noneMatch(v -> v.minado);
    }
    public void Minar (){
        minado = true;
    }
    public boolean isMarcado(){
        return marcado;
    }
    void setAberto(boolean aberto){
        this.aberto = aberto;
    }
    public boolean isMinado(){
        return minado;
    }
    public boolean isAberto(){
        return aberto;
    }
    public boolean isFechado(){
        return !aberto;
    }

    public int getColuna() {
        return coluna;
    }

    public int getLinha() {
        return linha;
    }
    boolean  objetivoAlcancado (){
        boolean desvendado = !minado && aberto;
        boolean protegido = minado && marcado;
        return desvendado || protegido;
    }
    long minasNaVizinhaca (){
        return vizinhos.stream().filter(v -> v.minado).count();
    }
    void reiniciar (){
        aberto = false;
        minado = false;
        marcado = false;
    }
    public String toString (){
        if (marcado){
            return "x";
        } else if (aberto && minado) {
            return "*";
        } else if (aberto && minasNaVizinhaca() > 0) {
            return Long.toString(minasNaVizinhaca());
        } else if (aberto) {
            return " ";
        }
        else {
            return "?";
        }
    }
}


