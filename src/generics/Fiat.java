package generics;

public class Fiat extends Carro {

    public Fiat(String modelo, int ano) {
        super(modelo, ano);
    }

    @Override
    public String getMarca() {
        return "Fiat";
    }
}
