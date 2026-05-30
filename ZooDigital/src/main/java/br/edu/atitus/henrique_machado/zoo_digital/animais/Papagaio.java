package br.edu.atitus.henrique_machado.zoo_digital.animais;

import br.edu.atitus.henrique_machado.zoo_digital.comportamentos.*;
import br.edu.atitus.henrique_machado.zoo_digital.especies.*;

public final class Papagaio extends Ave
        implements Corrida, Voo {

    public Papagaio(String nome, Integer idade) {
        super(nome, idade, "verde.");
    }

    @Override
    public void comer() {
        this.comer("frutas e sementes.");
    }

    @Override
    public void emitirSom() {
        System.out.println(
                this.getNome()
                        + " está falando e gritando!"
        );
    }

    @Override
    public void correr() {
        System.out.println(
                this.getNome()
                        + " está andando pelo galho."
        );
    }

    @Override
    public void voar() {
        System.out.println(
                this.getNome()
                        + " está voando pela floresta."
        );
    }
}
