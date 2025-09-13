import java.util.*;

public class PartA {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.println("Enter integers separated by space:");
        String[] inputs = sc.nextLine().split(" ");

        for (String str : inputs) {
            try {
                Integer num = Integer.parseInt(str); // Autoboxing
                numbers.add(num);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input: " + str);
            }
        }

        int sum = 0;
        for (Integer num : numbers) {
            sum += num; // Unboxing
        }

        System.out.println("Sum of integers: " + sum);
        sc.close();
    }
}
