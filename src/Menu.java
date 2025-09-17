import javax.swing.JPanel;
import javax.swing.JButton;
import java.awt.FlowLayout;
import java.io.File;
import java.util.ArrayList;
import javax.sound.sampled.*;
import java.io.IOException;

public class Menu extends JPanel {

    private ArrayList<File> playlist;
    private int musicaAtualIndex;
    private Clip clip;

    public Menu() {
        this.setLayout(new FlowLayout());

        JButton btnPlay = new JButton("Pausar");
        JButton btnProxima = new JButton("Próxima");
        JButton btnAnterior = new JButton("Anterior");
        JButton btnMute = new JButton("Mutar");

        this.add(btnPlay);
        this.add(btnProxima);
        this.add(btnAnterior);
        this.add(btnMute);

        playlist = new ArrayList<>();
        File pastaMusicas = new File("Musica");
        if (pastaMusicas.exists() && pastaMusicas.isDirectory()) {
            File[] arquivos = pastaMusicas.listFiles();
            if (arquivos != null) {
                for (File arquivo : arquivos) {
                    if (arquivo.getName().toLowerCase().endsWith(".wav")) {
                        playlist.add(arquivo);
                    }
                }
            }
        } else {
            System.err.println("Ops! A pasta 'Musica' não foi encontrada. Checa se o nome e o lugar estão certinhos.");
        }

        musicaAtualIndex = 0;
        if (!playlist.isEmpty()) {
            tocarMusica(playlist.get(musicaAtualIndex));
        } else {
            System.out.println("Nenhum arquivo de música .wav na pasta 'Musica'.");
        }

        btnPlay.addActionListener(e -> {
            if (clip != null) {
                if (clip.isRunning()) {
                    clip.stop();
                    btnPlay.setText("Tocar");
                } else {
                    clip.start();
                    btnPlay.setText("Pausar");
                }
            }
        });

        btnProxima.addActionListener(e -> {
            if (!playlist.isEmpty()) {
                if (clip != null) {
                    clip.stop();
                }
                musicaAtualIndex = (musicaAtualIndex + 1) % playlist.size();
                tocarMusica(playlist.get(musicaAtualIndex));
            }
        });

        btnAnterior.addActionListener(e -> {
            if (!playlist.isEmpty()) {
                if (clip != null) {
                    clip.stop();
                }
                musicaAtualIndex = (musicaAtualIndex - 1 + playlist.size()) % playlist.size();
                tocarMusica(playlist.get(musicaAtualIndex));
            }
        });

        btnMute.addActionListener(e -> {
            if (clip != null && clip.isControlSupported(BooleanControl.Type.MUTE)) {
                BooleanControl mute = (BooleanControl) clip.getControl(BooleanControl.Type.MUTE);
                mute.setValue(!mute.getValue());
            }
        });
    }

    private void tocarMusica(File musica) {
        try {
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(musica);
            clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.loop(Clip.LOOP_CONTINUOUSLY);
            System.out.println("Tocando: " + musica.getName());
        } catch (UnsupportedAudioFileException e) {
            System.err.println("Erro: Formato de arquivo não suportado. Tenta converter para .WAV.");
            e.printStackTrace();
        } catch (IOException | LineUnavailableException e) {
            System.err.println("Erro ao carregar ou tocar a música: " + musica.getName());
            e.printStackTrace();
        }
    }
}