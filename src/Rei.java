import javax.swing.ImageIcon;

public class Rei extends Peca {

    public Rei(int x, int y, String cor) {
        super(x, y, cor);
        if (cor.equals("Branca")) {
            this.imagem = new ImageIcon("imagens/rei_branco.png");
        } else {
            this.imagem = new ImageIcon("imagens/rei_preto.png");
        }
    }

    @Override
    public boolean movimentoValido(int novoX, int novoY, Tabuleiro tabuleiro) {
        int deltaX = Math.abs(novoX - this.x);
        int deltaY = Math.abs(novoY - this.y);
        return (deltaX <= 1 && deltaY <= 1);
    }
}