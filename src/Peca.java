import javax.swing.ImageIcon;

public abstract class Peca {
    protected int x, y; // Posição da peça no tabuleiro
    protected String cor; // "Branca" ou "Preta"
    protected ImageIcon imagem; // Imagem da peça

    public Peca(int x, int y, String cor) {
        this.x = x;
        this.y = y;
        this.cor = cor;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public String getCor() {
        return cor;
    }

    public ImageIcon getImagem() {
        return imagem;
    }

    public void setPosicao(int novoX, int novoY) {
        this.x = novoX;
        this.y = novoY;
    }

    // Este método será implementado por cada peça com sua própria regra de movimento.
    public abstract boolean movimentoValido(int novoX, int novoY, Tabuleiro tabuleiro);
}