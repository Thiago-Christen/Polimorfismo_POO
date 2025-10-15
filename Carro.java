package AulaPOO.src.Polimorfismo;

public class Carro extends Automovel {
    private int numeroPortas;

    public Carro() {
    }

    public Carro(String marca, String modelo, int ano, int numeroPortas) {
        super(marca,modelo,ano);
        this.numeroPortas = numeroPortas;
    }

    public void soarBuzina(){
        System.out.println("biiiiiiiiii");
    }

    public void derrapar(){
        System.out.println("Carro driftando!");
    }
}
