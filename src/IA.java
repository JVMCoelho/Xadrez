import java.util.ArrayList;
import java.util.Random;

public class IA {

    private Tabuleiro tabuleiro;
    private Random random;

    public IA(Tabuleiro tabuleiro) {
        this.tabuleiro = tabuleiro;
        this.random = new Random();
    }

    // Método principal da IA
    public void fazerMovimento() {
        ArrayList<int[]> movimentosPossiveis = new ArrayList<>();

        // Percorre o tabuleiro para encontrar todas as peças pretas
        for (int x = 0; x < Tabuleiro.TAMANHO; x++) {
            for (int y = 0; y < Tabuleiro.TAMANHO; y++) {
                Peca peca = tabuleiro.getPeca(x, y);
                // Se for uma peça preta (a cor da IA)
                if (peca != null && peca.getCor().equals("Preta")) {
                    // Percorre todas as casas para ver os movimentos válidos para essa peça
                    for (int novoX = 0; novoX < Tabuleiro.TAMANHO; novoX++) {
                        for (int novoY = 0; novoY < Tabuleiro.TAMANHO; novoY++) {
                            // Verifica se o movimento é válido
                            if (peca.movimentoValido(novoX, novoY, tabuleiro)) {
                                // Adiciona o movimento como uma opção
                                movimentosPossiveis.add(new int[]{x, y, novoX, novoY});
                            }
                        }
                    }
                }
            }
        }

        // Se houver movimentos válidos, a IA escolhe um aleatoriamente
        if (!movimentosPossiveis.isEmpty()) {
            int[] movimentoEscolhido = movimentosPossiveis.get(random.nextInt(movimentosPossiveis.size()));

            int xAtual = movimentoEscolhido[0];
            int yAtual = movimentoEscolhido[1];
            int novoX = movimentoEscolhido[2];
            int novoY = movimentoEscolhido[3];

            Peca peca = tabuleiro.getPeca(xAtual, yAtual);

            // Move a peça para a nova posição
            if (peca != null) {
                // Chama o método para mover a peça
                // Note: o tabuleiro precisa ter um método público para mover peças
                tabuleiro.setPeca(null, xAtual, yAtual);
                peca.setPosicao(novoX, novoY);
                tabuleiro.setPeca(peca, novoX, novoY);
            }
        }
    }
}