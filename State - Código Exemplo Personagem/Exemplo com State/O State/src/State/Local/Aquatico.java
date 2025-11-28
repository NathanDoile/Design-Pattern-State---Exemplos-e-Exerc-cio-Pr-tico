package State.Local;

import Domain.Personagem;

public class Aquatico implements LocalState{

    private Personagem personagem;

    public Aquatico(Personagem personagem){
        this.personagem = personagem;
    }

    @Override
    public void andar() {
        System.out.println("Não se pode andar dentro da água.");
    }

    @Override
    public void saltar() {

        personagem.setLocalState(new Terrestre(personagem));

        System.out.println(personagem.getNome() + " saiu da água.");
    }

    @Override
    public void voar() {
        System.out.println("Não se pode voar dentro da água.");
    }

    @Override
    public void nadar() {
        System.out.println(personagem.getNome() + " avançou no mapa.");
    }

    @Override
    public void mergulhar() {
        System.out.println(personagem.getNome() + " está mais profundo na água.");
    }
}
