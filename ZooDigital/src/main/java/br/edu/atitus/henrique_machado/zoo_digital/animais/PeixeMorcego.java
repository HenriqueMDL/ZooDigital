package br.edu.atitus.henrique_machado.zoo_digital.animais;

import br.edu.atitus.henrique_machado.zoo_digital.comportamentos.*;
import br.edu.atitus.henrique_machado.zoo_digital.especies.*;

public final class PeixeMorcego extends Peixe
        implements Nado, Predacao {

    public PeixeMorcego(String nome, int idade) {
        super(nome, idade, "Salgada.");
    }

    @Override
    public void comer() {
        this.comer("pequenos crustáceos e peixes.");
    }

    @Override
    public void emitirSom() {
        System.out.println(
                this.getNome()
                        + " está borbulhando."
        );
    }

    @Override
    public void nadar() {
        System.out.println(
                this.getNome()
                        + " está nadando tranquilamente."
        );
    }

    @Override
    public void cacar() {
        System.out.println(
                this.getNome()
                        + " está caçando pequenos crustáceos."
        );
    }
}