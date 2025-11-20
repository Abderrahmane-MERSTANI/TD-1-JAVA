package Td 1;

public class MainRectangle {
    public static void main(String[] args) {

        Rectangle r2 = new Rectangle();
        Rectangle r1 = new Rectangle();

        r1.width = 7.5;
        r1.height = 3.0;

        r2.width = 10.2;
        r2.height = 3.5;

        
        double area1 = r1.width * r1.height;
        double area2 = r2.width * r2.height;

        System.out.println("Aire du rectangle 1 : " + area1);
        System.out.println("Aire du rectangle 2 : " + area2);
    }
}
