public class MainAmeRect {
    public static void main(String[] args) {

        Rectangle r2 = new Rectangle();
        Rectangle r1 = new Rectangle();

        r1.setWidth(6.4);
        r1.setHeight(4.9);

        r2.setWidth(16.2);
        r2.setHeight(2.5);

        System.out.println("Rectangle 1 : " + r1.getWidth() + " x " + r1.getHeight());
        System.out.println("Aire = " + r1.area());

        System.out.println("Rectangle 2 : " + r2.getWidth() + " x " + r2.getHeight());
        System.out.println("Aire = " + r2.area());
    }
}
