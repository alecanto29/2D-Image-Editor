package ch.supsi.os.frontend.model;

public abstract class AbstractTransformation {
    protected String name;

    public abstract PixelModel[][] apply(PixelModel[][] matrix);

    public String getName() {
        return name;
    }
}
