package AulaPOO.src.Polimorfismo;

public class Motorista {
    public void buzinar(Automovel automovel) {
        automovel.soarBuzina();
    }

    public void realizar(Automovel automovel) {
            if (automovel instanceof Carro) {
                Carro x = (Carro)automovel; x.derrapar();
            }
            else if (automovel instanceof Caminhao) {
                Caminhao y = (Caminhao) automovel; y.basculhar();
            }
            else if (automovel instanceof Moto) {
                Moto z = (Moto)automovel; z.empinar();
            }
    }
}
