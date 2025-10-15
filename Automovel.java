package AulaPOO.src.Polimorfismo;

public class Automovel {
    protected String marca;
    protected String modelo;
    protected int ano;

    public Automovel() {}

    public Automovel(String marca, String modelo, int ano) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
    }

    public boolean ligarAutomovel() {
        return true;
    }

    public void soarBuzina(){
        System.out.println("Som de buzina");
    }
}
