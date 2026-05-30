package br.edu.atitus.henrique_machado.zoo_digital.animais;

import br.edu.atitus.henrique_machado.zoo_digital.comportamentos.*;
import br.edu.atitus.henrique_machado.zoo_digital.especies.*;

public final class Ornitorrinco extends Mamifero
        implements Corrida, Nado, Predacao {

    public Ornitorrinco(String nome, Integer idade) {
        super(nome, idade, true);
    }

    @Override
    public void comer() {
        this.comer("insetos e pequenos crustáceos.");
    }

    @Override
    public void emitirSom() {
        System.out.println(
                this.getNome()
                        + " está emitindo sons suaves."
        );
    }

    @Override
    public void correr() {
        System.out.println(
                this.getNome()
                        + " está caminhando pela margem do rio."
        );
    }

    @Override
    public void nadar() {
        System.out.println(
                this.getNome()
                        + " está nadando rapidamente."
        );
    }

    @Override
    public void cacar() {
        System.out.println(
                this.getNome()
                        + " está caçando pequenos invertebrados."
        );
    }
}
