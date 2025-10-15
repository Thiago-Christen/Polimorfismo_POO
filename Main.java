package AulaPOO.src.Polimorfismo;

public class Main {
    public static void main(String[] args) {
        Motorista motorista = new Motorista();
        Automovel automovel;
        automovel = new Carro();
        motorista.buzinar(automovel);
        motorista.realizar(automovel);
        automovel = new Moto();
        motorista.buzinar(automovel);
        automovel = new Caminhao();
        motorista.buzinar(automovel);
    }
}
