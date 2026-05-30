package br.edu.atitus.henrique_machado.zoo_digital.animais;

import br.edu.atitus.henrique_machado.zoo_digital.comportamentos.*;
import br.edu.atitus.henrique_machado.zoo_digital.especies.*;

public final class Cobra extends Reptil
        implements Predacao {

    public Cobra(String nome, Integer idade) {
        super(nome, idade, true);
    }

    @Override
    public void comer() {
        this.comer("roedores.");
    }

    @Override
    public void emitirSom() {
        System.out.println(
                this.getNome()
                        + " está sibilando!"
        );
    }

    @Override
    public void cacar() {
        System.out.println(
                this.getNome()
                        + " está caçando uma presa."
        );
    }
}