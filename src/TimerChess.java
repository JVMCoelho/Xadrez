import javax.swing.Timer;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.util.concurrent.TimeUnit;

public class TimerChess {

    private Timer timer;
    private long tempoRestante;
    private Tabuleiro tabuleiro;
    private String corJogador;

    public TimerChess(long duracaoSegundos, Tabuleiro tabuleiro, String corJogador) {
        this.tempoRestante = TimeUnit.SECONDS.toMillis(duracaoSegundos);
        this.tabuleiro = tabuleiro;
        this.corJogador = corJogador;

        this.timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (tempoRestante > 0) {
                    tempoRestante -= 1000;
                    tabuleiro.atualizarTempo(corJogador, getTempoFormatado());
                } else {
                    timer.stop();
                    // Aqui você pode adicionar a lógica de fim de jogo por tempo
                    System.out.println("Tempo esgotado! O jogador " + corJogador + " perdeu!");
                }
            }
        });
    }

    public void iniciar() {
        if (!timer.isRunning()) {
            timer.start();
        }
    }

    public void parar() {
        if (timer.isRunning()) {
            timer.stop();
        }
    }

    public String getTempoFormatado() {
        long minutos = TimeUnit.MILLISECONDS.toMinutes(tempoRestante);
        long segundos = TimeUnit.MILLISECONDS.toSeconds(tempoRestante) -
                TimeUnit.MINUTES.toSeconds(minutos);
        return String.format("%02d:%02d", minutos, segundos);
    }
}