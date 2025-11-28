import Domain.Personagem;

public class Main {
    public static void main(String[] args) {

        Personagem p = new Personagem("José", 10);

        p.andar();
        p.saltar();
        p.nadar();
        p.andar();
        p.saltar();
        p.andar();
        p.voar();
        p.mergulhar();
    }
}