package br.com.alura.minhasmusicas.modelos;

public class Minhas_Preferidas {

    public void  inclui(Audio audio){
        if(audio.getClassificacao() >= 9 ){
            System.out.println(audio.getTitulo() + " é considerado sucesso absoluto.");
        }else{
            System.out.println(audio.getTitulo() + " muito ouvido.");
        }
    }
}
