package br.edu.atitus.henrique_machado.zoo_digital.animais;

import br.edu.atitus.henrique_machado.zoo_digital.comportamentos.*;
import br.edu.atitus.henrique_machado.zoo_digital.especies.*;

public final class Jacare extends Reptil
        implements Corrida, Nado, Predacao {

    public Jacare(String nome, Integer idade) {
        super(nome, idade, true);
    }

    @Override
    public void comer() {
        this.comer("peixes e pequenos animais.");
    }

    @Override
    public void emitirSom() {
        System.out.println(
                this.getNome()
                        + " está grunhindo."
        );
    }

    @Override
    public void correr() {
        System.out.println(
                this.getNome()
                        + " está correndo perto do lago."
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
                        + " está caçando uma presa na margem."
        );
    }
}
