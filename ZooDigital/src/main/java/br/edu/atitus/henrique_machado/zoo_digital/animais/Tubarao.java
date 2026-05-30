package br.edu.atitus.henrique_machado.zoo_digital.animais;

import br.edu.atitus.henrique_machado.zoo_digital.comportamentos.*;
import br.edu.atitus.henrique_machado.zoo_digital.especies.*;

public final class Tubarao extends Peixe
        implements Nado, Predacao {

    public Tubarao(String nome, int idade) {
        super(nome, idade, "Salgada.");
    }

    @Override
    public void comer() {
        this.comer("peixes e focas.");
    }

    @Override
    public void emitirSom() {
        System.out.println(
                this.getNome()
                        + " está movimentando as águas silenciosamente."
        );
    }

    @Override
    public void nadar() {
        System.out.println(
                this.getNome()
                        + " está nadando rapidamente pelo oceano."
        );
    }

    @Override
    public void cacar() {
        System.out.println(
                this.getNome()
                        + " está caçando sua presa no oceano."
        );
    }
}
