package br.edu.atitus.henrique_machado.zoo_digital.especies;
public abstract class Ave extends Animal{
     
    private String corPenas;

    public Ave(String nome, Integer idade, String corPenas) {
        super(nome, "Ave", idade);
        this.setCorPenas(corPenas);
    }

    public String getCorPenas() {
        return corPenas;
    }

    public void setCorPenas(String corPenas) {
        this.corPenas = corPenas;
    }
    
    
    
}
