package ua.edu.ucu.apps.flowerstore.flower;

/** Flower colours; each one keeps its hex code, which toString() returns. */
public enum FlowerColor {
    RED("#FF0000"), BLUE("#0000FF"), WHITE("#FFFFFF"), YELLOW("#FFFF00");

    private final String code;

    FlowerColor(String code) {
        this.code = code;
    }

    @Override
    public String toString() {
        return code;
    }
}
