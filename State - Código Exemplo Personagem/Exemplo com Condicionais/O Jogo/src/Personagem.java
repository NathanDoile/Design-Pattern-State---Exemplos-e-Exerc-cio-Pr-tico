public class Personagem {

    private String nome;

    private int forca;

    private String objetoEmMao;

    private String local;

    public Personagem(String nome, int forca){
        this.nome = nome;
        this.forca = forca;
        this.local = "terrestre";
        this.objetoEmMao = "";
    }

    public void andar(){

        if(this.local == "aquatico"){
            System.out.println("Não se pode andar dentro da água.");
        }
        else if(this.local == "aereo"){
            System.out.println("Não se pode andar no ar.");
        }
        else if(this.local == "terrestre"){

            System.out.println(this.nome + " avançou no mapa.");
        }
    }

    public void saltar(){

        if(this.local == "aquatico"){

            this.local = "terrestre";
            System.out.println(this.nome + " saiu da água.");
        }
        else if(this.local == "aereo"){
            System.out.println("Não se pode saltar no ar.");
        }
        else if(this.local == "terrestre"){

            System.out.println(this.nome + " saltou.");
        }
    }

    public void voar(){

        if(this.local == "aquatico"){
            System.out.println("Não se pode voar dentro da água.");
        }
        else if(this.local == "aereo"){

            System.out.println(this.nome + " avançou no mapa.");
        }
        else if(this.local == "terrestre"){

            this.local = "aereo";
            System.out.println(this.nome + " está no ar.");
        }

    }

    public void nadar(){

        if(this.local == "aquatico"){

            System.out.println(this.nome + " avançou no mapa.");
        }
        else if(this.local == "aereo"){
            System.out.println("Não se pode nadar no ar.");
        }
        else if(this.local == "terrestre"){
            System.out.println("Não se pode nadar na terra.");
        }

    }

    public void mergulhar(){

        if(this.local == "aquatico"){

            System.out.println(this.nome + " está mais profundo na água.");
        }
        else if(this.local == "aereo"){

            this.local = "terrestre";

            System.out.println(this.nome + " está na terra.");
        }
        else if(this.local == "terrestre"){

            this.local = "aquatico";

            System.out.println(this.nome + " está na água.");
        }
    }
}
