package State.Local;

import Domain.Personagem;

public class Terrestre implements LocalState{

    private Personagem personagem;

    public Terrestre(Personagem personagem){
        this.personagem = personagem;
    }

    @Override
    public void andar() {
        System.out.println(personagem.getNome() + " avançou no mapa.");
    }

    @Override
    public void saltar() {
        System.out.println(personagem.getNome() + " saltou.");
    }

    @Override
    public void voar() {

        personagem.setLocalState(new Aereo(personagem));

        System.out.println(personagem.getNome() + " está no ar.");
    }

    @Override
    public void nadar() {
        System.out.println("Não se pode nadar na terra.");
    }

    @Override
    public void mergulhar() {

        personagem.setLocalState(new Aquatico(personagem));

        System.out.println(personagem.getNome() + " está na água.");
    }
}
