public class Main {
    public static void main(String[] args) {
        System.out.println(MathUtil.clamp(4, 2, 9));
        System.out.println(MathUtil.clamp(1, 0, 5));
        System.out.println(MathUtil.clamp(-4, 0, 10));
        System.out.println(MathUtil.clamp(4, 5, 6));
    }
}
