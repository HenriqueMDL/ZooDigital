package br.edu.atitus.henrique_machado.zoo_digital.animais;

import br.edu.atitus.henrique_machado.zoo_digital.comportamentos.*;
import br.edu.atitus.henrique_machado.zoo_digital.especies.*;

public final class Macaco extends Mamifero
        implements Corrida {

    public Macaco(String nome, Integer idade) {
        super(nome, idade, true);
    }

    @Override
    public void comer() {
        this.comer("frutas e insetos.");
    }

    @Override
    public void emitirSom() {
        System.out.println(
                this.getNome()
                        + " está guinchando!"
        );
    }

    @Override
    public void correr() {
        System.out.println(
                this.getNome()
                        + " está correndo e pulando entre as árvores."
        );
    }
}