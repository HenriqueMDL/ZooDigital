package br.edu.atitus.henrique_machado.zoo_digital.animais;

import br.edu.atitus.henrique_machado.zoo_digital.comportamentos.*;
import br.edu.atitus.henrique_machado.zoo_digital.especies.*;

public final class Crocodilo extends Reptil
        implements Corrida, Nado, Predacao {

    public Crocodilo(String nome, Integer idade) {
        super(nome, idade, true);
    }

    @Override
    public void comer() {
        this.comer("peixes e carne.");
    }

    @Override
    public void emitirSom() {
        System.out.println(
                this.getNome()
                        + " está rugindo baixo."
        );
    }

    @Override
    public void correr() {
        System.out.println(
                this.getNome()
                        + " está correndo próximo ao rio."
        );
    }

    @Override
    public void nadar() {
        System.out.println(
                this.getNome()
                        + " está nadando silenciosamente."
        );
    }

    @Override
    public void cacar() {
        System.out.println(
                this.getNome()
                        + " está emboscando uma presa."
        );
    }
}