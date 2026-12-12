package generics;

// Reúne o que todo carro tem. Cada classe filha informa a sua marca.
public abstract class Carro {

    private final String modelo;
    private final int ano;

    public Carro(String modelo, int ano) {
        this.modelo = modelo;
        this.ano = ano;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAno() {
        return ano;
    }

    public abstract String getMarca();

    @Override
    public String toString() {
        return getMarca() + " " + modelo + " (" + ano + ")";
    }
}
