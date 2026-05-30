package br.edu.atitus.henrique_machado.zoo_digital.animais;

import br.edu.atitus.henrique_machado.zoo_digital.comportamentos.*;
import br.edu.atitus.henrique_machado.zoo_digital.especies.*;

public final class Pato extends Ave
        implements Corrida, Nado, Voo {

    public Pato(String nome, Integer idade) {
        super(nome, idade, "branca.");
    }

    @Override
    public void comer() {
        this.comer("sementes e pequenos insetos.");
    }

    @Override
    public void emitirSom() {
        System.out.println(
                this.getNome()
                        + " está grasnando!"
        );
    }

    @Override
    public void correr() {
        System.out.println(
                this.getNome()
                        + " está andando rapidamente pelo lago."
        );
    }

    @Override
    public void nadar() {
        System.out.println(
                this.getNome()
                        + " está nadando tranquilamente."
        );
    }

    @Override
    public void voar() {
        System.out.println(
                this.getNome()
                        + " está voando sobre o lago."
        );
    }
}
