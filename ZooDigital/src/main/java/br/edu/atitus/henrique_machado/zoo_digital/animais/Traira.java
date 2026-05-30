package br.edu.atitus.henrique_machado.zoo_digital.animais;

import br.edu.atitus.henrique_machado.zoo_digital.comportamentos.*;
import br.edu.atitus.henrique_machado.zoo_digital.especies.*;

public final class Traira extends Peixe
        implements Nado, Predacao {

    public Traira(String nome, int idade) {
        super(nome, idade, "Doce.");
    }

    @Override
    public void comer() {
        this.comer("peixes menores.");
    }

    @Override
    public void emitirSom() {
        System.out.println(
                this.getNome()
                        + " está fazendo bolhas na água."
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
                        + " está caçando pequenos peixes."
        );
    }
}
