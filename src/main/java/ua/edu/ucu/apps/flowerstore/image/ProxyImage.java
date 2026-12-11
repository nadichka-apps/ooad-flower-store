package ua.edu.ucu.apps.flowerstore.image;

import java.nio.file.Path;

/** TODO: a virtual proxy for RealImage: load the real image on the first display, and only once. */
public class ProxyImage implements MyImage {
    private final Path path;
    private RealImage realImage;

    public ProxyImage(Path path) {
        if (path == null) throw new IllegalArgumentException("Path cannot be null");
        this.path = path;
    }

    @Override
    public String display() {
        if (realImage == null) realImage = new RealImage(path);
        return realImage.display();
    }
}
