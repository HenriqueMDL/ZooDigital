package br.edu.atitus.henrique_machado.zoo_digital.animais;

import br.edu.atitus.henrique_machado.zoo_digital.comportamentos.*;
import br.edu.atitus.henrique_machado.zoo_digital.especies.*;

public final class Pinguim extends Ave
        implements Nado, Predacao {

    public Pinguim(String nome, Integer idade) {
        super(nome, idade, "Preto e branco.");
    }

    @Override
    public void comer() {
        this.comer("peixes.");
    }

    @Override
    public void emitirSom() {
        System.out.println(
                this.getNome()
                        + " está grasnando!"
        );
    }

    @Override
    public void nadar() {
        System.out.println(
                this.getNome()
                        + " está nadando atrás de peixes."
        );
    }

    @Override
    public void cacar() {
        System.out.println(
                this.getNome()
                        + " está caçando krill no gelo."
        );
    }
}