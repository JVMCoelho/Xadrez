import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.JOptionPane;
import java.awt.BorderLayout;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Pergunta ao jogador qual cor ele quer jogar
            Object[] opcoes = {"Branca", "Preta"};
            String escolha = (String) JOptionPane.showInputDialog(
                    null,
                    "Escolha a sua cor:",
                    "Iniciar Jogo",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    opcoes,
                    opcoes[0]
            );

            if (escolha != null) {
                String corJogadorHumano = escolha;

                JFrame frame = new JFrame("Jogo de Xadrez - Você é " + corJogadorHumano);
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

                // Cria o tabuleiro e os timers
                Tabuleiro tabuleiro = new Tabuleiro(corJogadorHumano);
                TimerChess timerBrancas = new TimerChess(600, tabuleiro, "Branca");
                TimerChess timerPretas = new TimerChess(600, tabuleiro, "Preta");
                tabuleiro.setTimers(timerBrancas, timerPretas);

                // Cria o menu de música e o adiciona ao frame
                Menu menuMusica = new Menu();
                frame.add(menuMusica, BorderLayout.SOUTH);

                // Adiciona o tabuleiro no centro do frame
                frame.add(tabuleiro, BorderLayout.CENTER);

                // Ajusta o tamanho da janela
                frame.pack();

                // Centraliza a janela na tela
                frame.setLocationRelativeTo(null);

                // Deixa a janela visível
                frame.setVisible(true);

                // Inicia o timer do jogador que começa o jogo
                if (corJogadorHumano.equals("Branca")) {
                    timerBrancas.iniciar();
                } else {
                    timerPretas.iniciar();
                }
            } else {
                // Se o usuário fechar a janela, encerra o programa
                System.exit(0);
            }
        });
    }
}