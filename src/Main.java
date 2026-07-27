import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== Assignment 3 =====");
            System.out.println("1. Check Anagrams");
            System.out.println("2. Find K-th Smallest");
            System.out.println("3. Find Median");
            System.out.println("4. Shipping Capacity");
            System.out.println("0. Exit");

            System.out.print("Choose: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 0) {
                System.out.println("Program finished.");
                break;
            }

            if (choice == 1) {

                System.out.print("Enter first word: ");
                String firstWord = scanner.nextLine();

                System.out.print("Enter second word: ");
                String secondWord = scanner.nextLine();

                if (checkAnagrams(firstWord, secondWord)) {
                    System.out.println("YES");
                } else {
                    System.out.println("NO");
                }

            } else if (choice == 2) {

                System.out.print("Enter array size: ");
                int arraySize = scanner.nextInt();

                int[] numbers = new int[arraySize];

                System.out.println("Enter numbers:");

                for (int i = 0; i < arraySize; i++) {
                    numbers[i] = scanner.nextInt();
                }

                System.out.print("Enter k: ");
                int k = scanner.nextInt();

                bubbleSort(numbers);

                System.out.println("Answer: " + numbers[k - 1]);

            } else if (choice == 3) {

                System.out.print("Enter array size: ");
                int arraySize = scanner.nextInt();

                int[] numbers = new int[arraySize];

                System.out.println("Enter numbers:");

                for (int i = 0; i < arraySize; i++) {
                    numbers[i] = scanner.nextInt();
                }

                bubbleSort(numbers);

                if (arraySize % 2 == 1) {

                    System.out.println("Median: " + numbers[arraySize / 2]);

                } else {

                    double median =
                            (numbers[arraySize / 2] + numbers[arraySize / 2 - 1]) / 2.0;

                    System.out.println("Median: " + median);

                }

            } else if (choice == 4) {

                calculateShippingCapacity(scanner);

            } else {

                System.out.println("Wrong choice.");

            }

        }

        scanner.close();
    }

    public static boolean checkAnagrams(String firstWord, String secondWord) {

        if (firstWord.length() != secondWord.length()) {
            return false;
        }

        char[] firstLetters = firstWord.toCharArray();
        char[] secondLetters = secondWord.toCharArray();

        bubbleSortCharacters(firstLetters);
        bubbleSortCharacters(secondLetters);

        for (int i = 0; i < firstLetters.length; i++) {

            if (firstLetters[i] != secondLetters[i]) {
                return false;
            }

        }

        return true;

    }

    public static void bubbleSortCharacters(char[] letters) {

        for (int i = 0; i < letters.length - 1; i++) {

            for (int j = 0; j < letters.length - i - 1; j++) {

                if (letters[j] > letters[j + 1]) {

                    char temp = letters[j];
                    letters[j] = letters[j + 1];
                    letters[j + 1] = temp;

                }

            }

        }

    }

    public static void bubbleSort(int[] numbers) {

        for (int i = 0; i < numbers.length - 1; i++) {

            for (int j = 0; j < numbers.length - i - 1; j++) {

                if (numbers[j] > numbers[j + 1]) {

                    int temp = numbers[j];
                    numbers[j] = numbers[j + 1];
                    numbers[j + 1] = temp;

                }

            }

        }

    }
    public static void calculateShippingCapacity(Scanner scanner) {

        System.out.print("Enter number of packages: ");
        int packageCount = scanner.nextInt();

        int[] weights = new int[packageCount];

        System.out.println("Enter package weights:");

        for (int i = 0; i < packageCount; i++) {
            weights[i] = scanner.nextInt();
        }

        System.out.print("Enter number of days: ");
        int days = scanner.nextInt();

        int left = weights[0];
        int right = 0;

        for (int i = 0; i < packageCount; i++) {

            if (weights[i] > left) {
                left = weights[i];
            }

            right = right + weights[i];

        }

        int answer = right;

        while (left <= right) {

            int middle = (left + right) / 2;

            if (canShipPackages(weights, days, middle)) {

                answer = middle;
                right = middle - 1;

            } else {

                left = middle + 1;

            }

        }

        System.out.println("Minimum capacity: " + answer);

    }

    public static boolean canShipPackages(int[] weights, int days, int capacity) {

        int usedDays = 1;
        int currentWeight = 0;

        for (int i = 0; i < weights.length; i++) {

            if (currentWeight + weights[i] <= capacity) {

                currentWeight = currentWeight + weights[i];

            } else {

                usedDays++;
                currentWeight = weights[i];

            }

        }

        if (usedDays <= days) {
            return true;
        } else {
            return false;
        }

    }

}
