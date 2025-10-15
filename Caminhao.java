package AulaPOO.src.Polimorfismo;

public class Caminhao extends Automovel {
    private float capacidadeCarga;

    public Caminhao() {

    }

    public Caminhao(String marca, String modelo, int ano, float capacidadeCarga) {
        super(marca,modelo,ano);
        this.capacidadeCarga = capacidadeCarga;
    }

    public void soarBuzina(){
        System.out.println("bommm");
    }

    public void basculhar(){
        System.out.println("Caçamba movimentando");
    }
}
