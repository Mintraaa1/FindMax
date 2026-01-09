public class FindMax01 {
    public static void main(String[] args) {

        int a = 10;
        int b = 555;
        int c = 25;

        if (a > b && a > c) {
            System.out.println("A");
        } else if (b > a && b > c) {
            System.out.println("B");
        } else {
            System.out.println("C");
        }
    }
}
