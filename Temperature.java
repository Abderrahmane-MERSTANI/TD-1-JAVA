public class Temperature {
    private double value;

    public Temperature(double value) {
        if (value < -273.15) {
            throw new IllegalArgumentException("La température ne peut pas être inférieure à -273.15°C (zéro absolu)");
        }
        this.value = value;
    }

    public double getValue() {
        return value;
    }

    public void setValue(double value) {
        if (value < -273.15) {
            throw new IllegalArgumentException("La température ne peut pas être inférieure à -273.15°C (zéro absolu)");
        }
        this.value = value;
    }
}
