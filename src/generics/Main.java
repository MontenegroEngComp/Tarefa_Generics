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
    }
}
