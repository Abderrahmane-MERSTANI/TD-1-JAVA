public class Main {
    public static void main(String[] args) {
        try {
            Email e1 = new Email("abderrahmane@example.com");
            Email e2 = new Email("akram@example.com");

            System.out.println(e1);
            System.out.println(e2);

            Email invalidEmail = new Email("invalid-email");
        } catch (IllegalArgumentException e) {
            System.out.println("Exception : " + e.getMessage());
        }
    }
}
