package ua.edu.ucu.apps.flowerstore.store;

import java.util.List;
import ua.edu.ucu.apps.flowerstore.flower.Flower;

public class Store {
    private final java.util.List<Flower> flowers = new java.util.ArrayList<>();

    public void add(Flower flower) {
        if (flower == null) throw new IllegalArgumentException("Flower cannot be null");
        flowers.add(new Flower(flower));
    }

    public List<Flower> search(FlowerSpec spec) {
        if (spec == null) throw new IllegalArgumentException("Specification cannot be null");
        return flowers.stream().filter(spec::matches).map(Flower::new).toList();
    }
}
