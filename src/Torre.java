import javax.swing.ImageIcon;

public class Torre extends Peca {

    public Torre(int x, int y, String cor) {
        super(x, y, cor);
        if (cor.equals("Branca")) {
            this.imagem = new ImageIcon("imagens/torre_branca.png");
        } else {
            this.imagem = new ImageIcon("imagens/torre_preta.png");
        }
    }

    @Override
    public boolean movimentoValido(int novoX, int novoY, Tabuleiro tabuleiro) {
        int deltaX = Math.abs(novoX - this.x);
        int deltaY = Math.abs(novoY - this.y);

        // O movimento da Torre deve ser estritamente horizontal ou vertical.
        return (deltaX > 0 && deltaY == 0) || (deltaX == 0 && deltaY > 0);
    }
}