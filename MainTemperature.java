public class MainTemperature {
    public static void main(String[] args) {
        try {
            Temperature t1 = new Temperature(25.0);
            System.out.println("Température valide : " + t1.getValue() + "°C");

            t1.setValue(100.0);
            System.out.println("Température après modification : " + t1.getValue() + "°C");

            Temperature t2 = new Temperature(-300.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Exception attrapée : " + e.getMessage());
        }

        try {
            Temperature t3 = new Temperature(20.0);
            t3.setValue(-500.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Exception attrapée lors du setValue : " + e.getMessage());
        }
    }
}
