public class ModifyArray {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4};

        numbers[2] = 10;

        for (int i = 0; i < numbers.length; i++) {
            System.out.println(numbers[i]);
        }
    }
}