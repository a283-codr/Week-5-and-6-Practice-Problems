public class ErrorhandlingusingSystemexit {
    public static void main(String[] args) {
        int index = -1;

        if (index < 0) {
            System.err.println("Invalid index! Exiting program...");
            System.exit(0);
        }

        int[] numbers = {1, 2, 3};
        System.out.println(numbers[index]);
    }
}