package State.Local;

import Domain.Personagem;

public class Aereo implements LocalState{

    private Personagem personagem;

    public Aereo(Personagem personagem){
        this.personagem = personagem;
    }

    @Override
    public void andar() {
        System.out.println("Não se pode andar no ar.");
    }

    @Override
    public void saltar() {
        System.out.println("Não se pode saltar no ar.");
    }

    @Override
    public void voar() {
        System.out.println(personagem.getNome() + " avançou no mapa.");
    }

    @Override
    public void nadar() {
        System.out.println("Não se pode nadar no ar.");
    }

    @Override
    public void mergulhar() {

        personagem.setLocalState(new Terrestre(personagem));

        System.out.println(personagem.getNome() + " está na terra.");
    }
}
