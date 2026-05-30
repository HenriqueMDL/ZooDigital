package br.edu.atitus.henrique_machado.zoo_digital.especies;
public abstract class Mamifero extends Animal {

    public Mamifero(String nome, Integer idade, Boolean temPelos) {
        super(nome, "Mamífero", idade);
        this.setTemPelos(temPelos);
    }

    private Boolean temPelos;

    public Boolean getTemPelos() {
        return temPelos;
    }

    public void setTemPelos(Boolean temPelos) {
        this.temPelos = temPelos;
    }

    public void amamentar() {
        System.out.println(this.getNome() + " está amamentando seus filhotinhos.");
    }
    
    
}
