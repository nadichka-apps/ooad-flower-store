package ua.edu.ucu.apps.flowerstore.store;

import java.util.List;

/**
 * A bucket of packs. TODO: implement. How should getPrice() get the price of each pack
 * without breaking the Law of Demeter?
 */
public class FlowerBucket implements Item {
    private final java.util.List<FlowerPack> packs = new java.util.ArrayList<>();

    public void add(FlowerPack pack) {
        if (pack == null) throw new IllegalArgumentException("Pack cannot be null");
        packs.add(pack);
    }

    public List<FlowerPack> getPacks() {
        return java.util.Collections.unmodifiableList(packs);
    }

    @Override
    public double getPrice() {
        return packs.stream().mapToDouble(FlowerPack::getPrice).sum();
    }

    @Override
    public String getDescription() {
        return "Flower bucket";
    }
}
