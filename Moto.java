package AulaPOO.src.Polimorfismo;

public class Moto extends Automovel {
    private String tipoGuidao;

    public Moto() {

    }

    public Moto(String marca, String modelo, int ano, String tipoGuidao) {
        super(marca,modelo,ano);
        this.tipoGuidao = tipoGuidao;
    }

    public void soarBuzina(){
        System.out.println("bii bii");
    }

    public void empinar(){
        System.out.println("Moto empinando");
    }
}
