import javax.swing.JPanel;
import java.awt.GridLayout;
import java.awt.Graphics;
import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JLabel;
import java.awt.BorderLayout;
import java.awt.Dimension;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class Tabuleiro extends JPanel {

    public static final int TAMANHO = 8;
    private Peca[][] pecas;
    private String turnoAtual;
    private Peca pecaSelecionada;
    private int xSelecionado = -1, ySelecionado = -1;
    private String corJogadorHumano;

    private TimerChess timerBrancas;
    private TimerChess timerPretas;
    private JLabel labelTempoBrancas;
    private JLabel labelTempoPretas;

    private IA ia;

    public Tabuleiro(String corJogadorHumano) {
        this.corJogadorHumano = corJogadorHumano;
        this.setLayout(new BorderLayout());

        this.setPreferredSize(new Dimension(800, 800));

        this.ia = new IA(this);

        labelTempoBrancas = new JLabel("Tempo Brancas: --:--");
        labelTempoPretas = new JLabel("Tempo Pretas: --:--");

        this.add(labelTempoBrancas, BorderLayout.NORTH);
        this.add(labelTempoPretas, BorderLayout.SOUTH);

        JPanel tabuleiroPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                int casaLargura = getWidth() / TAMANHO;
                int casaAltura = getHeight() / TAMANHO;

                for (int i = 0; i < TAMANHO; i++) {
                    for (int j = 0; j < TAMANHO; j++) {
                        if ((i + j) % 2 == 0) {
                            g.setColor(new Color(240, 217, 181));
                        } else {
                            g.setColor(new Color(181, 136, 99));
                        }
                        g.fillRect(i * casaLargura, j * casaAltura, casaLargura, casaAltura);

                        Peca peca = pecas[i][j];
                        if (peca != null && peca.getImagem() != null) {
                            g.drawImage(peca.getImagem().getImage(), i * casaLargura, j * casaAltura, casaLargura, casaAltura, this);
                        }
                    }
                }

                if (pecaSelecionada != null) {
                    g.setColor(new Color(255, 255, 0, 100));
                    g.fillRect(xSelecionado * casaLargura, ySelecionado * casaAltura, casaLargura, casaAltura);
                }
            }
        };

        tabuleiroPanel.setLayout(new GridLayout(TAMANHO, TAMANHO));
        this.pecas = new Peca[TAMANHO][TAMANHO];
        this.turnoAtual = "Branca";
        iniciarTabuleiro();

        tabuleiroPanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int x = e.getX() / (tabuleiroPanel.getWidth() / TAMANHO);
                int y = e.getY() / (tabuleiroPanel.getHeight() / TAMANHO);

                if (turnoAtual.equals(corJogadorHumano)) {
                    if (pecaSelecionada == null) {
                        Peca peca = getPeca(x, y);
                        if (peca != null && peca.getCor().equals(turnoAtual)) {
                            pecaSelecionada = peca;
                            xSelecionado = x;
                            ySelecionado = y;
                            System.out.println("Peça selecionada: " + peca.getClass().getSimpleName() + " em (" + x + "," + y + ")");
                            tabuleiroPanel.repaint();
                        }
                    } else {
                        boolean movimentoRealizado = moverPeca(pecaSelecionada, x, y);

                        if (movimentoRealizado) {
                            System.out.println("Peça movida para (" + x + "," + y + ")");
                            alternarTurno();
                        } else {
                            System.out.println("Movimento inválido.");
                        }

                        pecaSelecionada = null;
                        xSelecionado = -1;
                        ySelecionado = -1;
                        tabuleiroPanel.repaint();
                    }
                }
            }
        });

        this.add(tabuleiroPanel, BorderLayout.CENTER);
    }

    public void setTimers(TimerChess timerBrancas, TimerChess timerPretas) {
        this.timerBrancas = timerBrancas;
        this.timerPretas = timerPretas;
    }

    public void atualizarTempo(String cor, String tempo) {
        if (cor.equals("Branca")) {
            labelTempoBrancas.setText("Tempo Brancas: " + tempo);
        } else {
            labelTempoPretas.setText("Tempo Pretas: " + tempo);
        }
    }

    public Peca getPeca(int x, int y) {
        if (x >= 0 && x < TAMANHO && y >= 0 && y < TAMANHO) {
            return pecas[x][y];
        }
        return null;
    }

    public void setPeca(Peca peca, int x, int y) {
        if (x >= 0 && x < TAMANHO && y >= 0 && y < TAMANHO) {
            pecas[x][y] = peca;
        }
    }

    public String getTurnoAtual() {
        return turnoAtual;
    }

    private void alternarTurno() {
        if (this.turnoAtual.equals("Branca")) {
            this.turnoAtual = "Preta";
            if (timerBrancas != null) timerBrancas.parar();
            if (timerPretas != null) timerPretas.iniciar();
            if (!this.turnoAtual.equals(corJogadorHumano)) {
                ia.fazerMovimento();
                alternarTurno();
            }
        } else {
            this.turnoAtual = "Branca";
            if (timerPretas != null) timerPretas.parar();
            if (timerBrancas != null) timerBrancas.iniciar();
            if (!this.turnoAtual.equals(corJogadorHumano)) {
                ia.fazerMovimento();
                alternarTurno();
            }
        }
    }

    private boolean moverPeca(Peca peca, int novoX, int novoY) {
        if (peca == null) {
            return false;
        }

        int xAtual = peca.getX();
        int yAtual = peca.getY();

        if (xAtual == novoX && yAtual == novoY) {
            return false;
        }

        if (peca.movimentoValido(novoX, novoY, this)) {
            Peca pecaAlvo = getPeca(novoX, novoY);
            if (pecaAlvo != null && pecaAlvo.getCor().equals(peca.getCor())) {
                return false;
            }

            if (pecaAlvo != null && pecaAlvo instanceof Rei) {
                String vencedor = peca.getCor();
                fimDeJogo(vencedor);
                return true;
            }

            setPeca(null, xAtual, yAtual);
            peca.setPosicao(novoX, novoY);
            setPeca(peca, novoX, novoY);

            if (peca instanceof Peao) {
                ((Peao) peca).setPrimeiroMovimento(false);
            }

            return true;
        }

        return false;
    }

    private void fimDeJogo(String vencedor) {
        if (timerBrancas != null) timerBrancas.parar();
        if (timerPretas != null) timerPretas.parar();

        String mensagem;
        if (vencedor.equals(corJogadorHumano)) {
            mensagem = "Parabéns, você ganhou!";
        } else {
            mensagem = "Fim de jogo. Você perdeu.";
        }

        JOptionPane.showMessageDialog(this, mensagem, "Fim de Jogo", JOptionPane.INFORMATION_MESSAGE);

        JFrame topFrame = (JFrame) SwingUtilities.getWindowAncestor(this);
        topFrame.dispose();
        Main.main(new String[]{});
    }


    private void iniciarTabuleiro() {
        setPeca(new Torre(0, 0, "Preta"), 0, 0);
        setPeca(new Cavalo(1, 0, "Preta"), 1, 0);
        setPeca(new Bispo(2, 0, "Preta"), 2, 0);
        setPeca(new Rainha(3, 0, "Preta"), 3, 0);
        setPeca(new Rei(4, 0, "Preta"), 4, 0);
        setPeca(new Bispo(5, 0, "Preta"), 5, 0);
        setPeca(new Cavalo(6, 0, "Preta"), 6, 0);
        setPeca(new Torre(7, 0, "Preta"), 7, 0);
        for (int i = 0; i < 8; i++) {
            setPeca(new Peao(i, 1, "Preta"), i, 1);
        }

        setPeca(new Torre(0, 7, "Branca"), 0, 7);
        setPeca(new Cavalo(1, 7, "Branca"), 1, 7);
        setPeca(new Bispo(2, 7, "Branca"), 2, 7);
        setPeca(new Rainha(3, 7, "Branca"), 3, 7);
        setPeca(new Rei(4, 7, "Branca"), 4, 7);
        setPeca(new Bispo(5, 7, "Branca"), 5, 7);
        setPeca(new Cavalo(6, 7, "Branca"), 6, 7);
        setPeca(new Torre(7, 7, "Branca"), 7, 7);
        for (int i = 0; i < 8; i++) {
            setPeca(new Peao(i, 6, "Branca"), i, 6);
        }
    }
}