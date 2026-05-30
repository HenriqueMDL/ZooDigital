package br.edu.atitus.henrique_machado.zoo_digital.animais;

import br.edu.atitus.henrique_machado.zoo_digital.comportamentos.*;
import br.edu.atitus.henrique_machado.zoo_digital.especies.*;

public final class Tartaruga extends Reptil
        implements Nado {

    public Tartaruga(String nome, Integer idade) {
        super(nome, idade, true);
    }

    @Override
    public void comer() {
        this.comer("algas e pequenos vegetais.");
    }

    @Override
    public void emitirSom() {
        System.out.println(
                this.getNome()
                        + " está fazendo sons suaves."
        );
    }

    @Override
    public void nadar() {
        System.out.println(
                this.getNome()
                        + " está nadando lentamente."
        );
    }
}
