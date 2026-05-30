package br.edu.atitus.henrique_machado.zoo_digital.animais;

import br.edu.atitus.henrique_machado.zoo_digital.comportamentos.*;
import br.edu.atitus.henrique_machado.zoo_digital.especies.*;

public final class Gato extends Mamifero
        implements Corrida, Nado, Predacao {

    public Gato(String nome, Integer idade) {
        super(nome, idade, true);
    }

    @Override
    public void comer() {
        this.comer("carne.");
    }

    @Override
    public void emitirSom() {
        System.out.println(
                this.getNome()
                        + " está miando!"
        );
    }

    @Override
    public void nadar() {
        System.out.println(
                this.getNome()
                        + " está nadando apavorado!"
        );
    }

    @Override
    public void correr() {
        System.out.println(
                this.getNome()
                        + " está correndo pelo telhado!"
        );
    }

    @Override
    public void cacar() {
        System.out.println(
                this.getNome()
                        + " está caçando um rato."
        );
    }
}