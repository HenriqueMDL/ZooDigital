package br.edu.atitus.henrique_machado.zoo_digital.animais;

import br.edu.atitus.henrique_machado.zoo_digital.comportamentos.*;
import br.edu.atitus.henrique_machado.zoo_digital.especies.*;

public final class Casuar extends Ave
        implements Corrida {

    public Casuar(String nome, Integer idade) {
        super(nome, idade, "preta.");
    }

    @Override
    public void comer() {
        this.comer("frutas e pequenos animais.");
    }

    @Override
    public void emitirSom() {
        System.out.println(
                this.getNome()
                        + " está emitindo sons graves."
        );
    }

    @Override
    public void correr() {
        System.out.println(
                this.getNome()
                        + " está correndo rapidamente pela floresta."
        );
    }
}