package Domain;

import State.Local.LocalState;
import State.Local.Terrestre;

public class Personagem {

    private String nome;

    private int forca;

    private String objetoEmMao;

    private LocalState localState;

    public Personagem(String nome, int forca){
        this.nome = nome;
        this.forca = forca;
        this.localState = new Terrestre(this);
        this.objetoEmMao = "";
    }

    public void andar(){
        localState.andar();
    }

    public void saltar(){
        localState.saltar();
    }

    public void voar(){
        localState.voar();
    }

    public void nadar(){
        localState.nadar();
    }

    public void mergulhar(){
        localState.mergulhar();
    }

    public String getNome() {
        return nome;
    }

    public int getForca() {
        return forca;
    }

    public String getObjetoEmMao() {
        return objetoEmMao;
    }

    public LocalState getLocalState() {
        return localState;
    }

    public void setLocalState(LocalState localState){
        this.localState = localState;
    }
}

