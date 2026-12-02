public class AppTest {
    public static void main(String[] args) {
        int a = 100;
        int b = 200;
        int sum = a + b;
        System.out.println("Testing java application");
        System.out.println("Value of a = " + a);
        System.out.println("Value of b = " + b);
        System.out.println("Sum = " + sum);

        if (sum == 300) {
            System.out.println("Test passed.");
        }else{
            throw new RuntimeException("Test failed.");
        }
    }
}
