import javax.swing.ImageIcon;

public class Peao extends Peca {

    private boolean primeiroMovimento = true;

    public Peao(int x, int y, String cor) {
        super(x, y, cor);
        if (cor.equals("Branca")) {
            this.imagem = new ImageIcon("imagens/peao_branco.png");
        } else {
            this.imagem = new ImageIcon("imagens/peao_preto.png");
        }
    }

    @Override
    public boolean movimentoValido(int novoX, int novoY, Tabuleiro tabuleiro) {
        int direcao = (this.cor.equals("Branca")) ? -1 : 1;

        int deltaX = novoX - this.x;
        int deltaY = novoY - this.y;

        // Movimento de avanço (não captura)
        if (deltaX == 0) {
            // Movimento de uma casa para a frente
            if (deltaY == direcao) {
                return tabuleiro.getPeca(novoX, novoY) == null;
            }
            // Movimento de duas casas (apenas no primeiro movimento)
            if (primeiroMovimento && deltaY == 2 * direcao) {
                return tabuleiro.getPeca(novoX, novoY) == null && tabuleiro.getPeca(this.x, this.y + direcao) == null;
            }
        }

        // Movimento de captura na diagonal
        if (Math.abs(deltaX) == 1 && deltaY == direcao) {
            Peca pecaAlvo = tabuleiro.getPeca(novoX, novoY);
            return pecaAlvo != null && !pecaAlvo.getCor().equals(this.cor);
        }

        return false;
    }

    public void setPrimeiroMovimento(boolean valor) {
        this.primeiroMovimento = valor;
    }
}