package br.edu.atitus.henrique_machado.zoo_digital.animais;

import br.edu.atitus.henrique_machado.zoo_digital.comportamentos.*;
import br.edu.atitus.henrique_machado.zoo_digital.especies.*;

public final class Arraia extends Peixe
        implements Nado, Predacao {

    public Arraia(String nome, int idade) {
        super(nome, idade, "Salgada.");
    }

    @Override
    public void comer() {
        this.comer("pequenos peixes e crustáceos.");
    }

    @Override
    public void emitirSom() {
        System.out.println(
                this.getNome()
                        + " está fazendo sons suaves na água."
        );
    }

    @Override
    public void nadar() {
        System.out.println(
                this.getNome()
                        + " está deslizando pelo fundo do mar."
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