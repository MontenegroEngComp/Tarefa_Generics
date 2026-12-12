package generics;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // O tipo da lista é a classe abstrata: ela aceita qualquer filha de Carro e recusa todo o resto.
        List<Carro> carros = new ArrayList<>();
        carros.add(new Honda("Civic", 2022));
        carros.add(new Toyota("Corolla", 2023));
        carros.add(new Fiat("Argo", 2021));

        List<Honda> hondas = new ArrayList<>();
        hondas.add(new Honda("City", 2024));

        imprimirCarros(carros);
        imprimirCarros(hondas);
    }

    // O wildcard aceita a lista de Carro e a de qualquer filha. Com List<Carro>, a lista de Honda não seria aceita.
    public static void imprimirCarros(List<? extends Carro> carros) {
        for (Carro carro : carros) {
            System.out.println(carro);
        }
    }
}
