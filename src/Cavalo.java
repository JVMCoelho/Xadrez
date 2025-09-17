import javax.swing.ImageIcon;

public class Cavalo extends Peca {

    public Cavalo(int x, int y, String cor) {
        super(x, y, cor);
        if (cor.equals("Branca")) {
            this.imagem = new ImageIcon("imagens/cavalo_branco.png");
        } else {
            this.imagem = new ImageIcon("imagens/cavalo_preto.png");
        }
    }

    @Override
    public boolean movimentoValido(int novoX, int novoY, Tabuleiro tabuleiro) {
        int deltaX = Math.abs(novoX - this.x);
        int deltaY = Math.abs(novoY - this.y);


        return (deltaX == 2 && deltaY == 1) || (deltaX == 1 && deltaY == 2);
    }
}