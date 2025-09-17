import javax.swing.ImageIcon;

public class Bispo extends Peca {

    public Bispo(int x, int y, String cor) {
        super(x, y, cor);
        if (cor.equals("Branca")) {
            this.imagem = new ImageIcon("imagens/bispo_branco.png");
        } else {
            this.imagem = new ImageIcon("imagens/bispo_preto.png");
        }
    }

    @Override
    public boolean movimentoValido(int novoX, int novoY, Tabuleiro tabuleiro) {
        int deltaX = Math.abs(novoX - this.x);
        int deltaY = Math.abs(novoY - this.y);


        return deltaX == deltaY;
    }
}