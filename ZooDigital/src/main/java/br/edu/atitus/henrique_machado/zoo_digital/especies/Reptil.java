package br.edu.atitus.henrique_machado.zoo_digital.especies;
public abstract class Reptil extends Animal {

    private Boolean possuiEscamas;

    public Reptil(String nome,
                  Integer idade,
                  Boolean possuiEscamas) {

        super(nome, "Réptil", idade);
        this.setPossuiEscamas(possuiEscamas);
    }

    public Boolean getPossuiEscamas() {
        return possuiEscamas;
    }

    public void setPossuiEscamas(Boolean possuiEscamas) {
        this.possuiEscamas = possuiEscamas;
    }
}