package br.com.alura.minhasmusicas.principal;

import br.com.alura.minhasmusicas.modelos.Minhas_Preferidas;
import br.com.alura.minhasmusicas.modelos.Musica;
import br.com.alura.minhasmusicas.modelos.Podcast;

public class Principal {
    public static void main(String[] args) {
        Musica minhamusica = new Musica();
        minhamusica.setTitulo("Forever");
        minhamusica.setBanda("Kiss");

        for (int i = 0; i < 100; i++) {
            minhamusica.reproduz();
        }

        for (int i = 0; i < 50; i++) {
            minhamusica.curte();
        }

        Podcast meupodcast = new Podcast();
        meupodcast.setTitulo("MBL");
        meupodcast.setDescricao("Podcast de politica");

        for (int i = 0; i < 50; i++) {
            meupodcast.reproduz();

        }

        for (int i = 0; i < 60; i++) {
            meupodcast.curte();
        }

        Minhas_Preferidas preferidas = new Minhas_Preferidas();
        preferidas.inclui(meupodcast);
        preferidas.inclui(minhamusica);

    }
}
