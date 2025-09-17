import javax.swing.ImageIcon;

public class Rainha extends Peca {

    public Rainha(int x, int y, String cor) {
        super(x, y, cor);
        if (cor.equals("Branca")) {
            this.imagem = new ImageIcon("imagens/rainha_branca.png");
        } else {
            this.imagem = new ImageIcon("imagens/rainha_preta.png");
        }
    }

    @Override
    public boolean movimentoValido(int novoX, int novoY, Tabuleiro tabuleiro) {
        int deltaX = Math.abs(novoX - this.x);
        int deltaY = Math.abs(novoY - this.y);

        // A Rainha se move na horizontal, vertical ou diagonal.
        if (deltaX == 0 || deltaY == 0) {
            return true;
        }

        if (deltaX == deltaY) {
            return true;
        }

        return false;
    }
}