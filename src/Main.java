import java.util.Scanner;

class ADSAssignment {

    // Sort numbers in ascending order (Bubble Sort)
    public static void sortNumbersAscending(int[] values) {
        for (int pass = 0; pass < values.length - 1; pass++) {
            for (int i = 0; i < values.length - pass - 1; i++) {
                if (values[i] > values[i + 1]) {
                    int temp = values[i];
                    values[i] = values[i + 1];
                    values[i + 1] = temp;
                }
            }
        }
    }

    // Sort characters in ascending order (Bubble Sort)
    public static void sortCharactersAscending(char[] values) {
        for (int pass = 0; pass < values.length - 1; pass++) {
            for (int i = 0; i < values.length - pass - 1; i++) {
                if (values[i] > values[i + 1]) {
                    char temp = values[i];
                    values[i] = values[i + 1];
                    values[i + 1] = temp;
                }
            }
        }
    }

    // Check if two strings are anagrams
    public static void checkAnagramStrings(Scanner scanner) {
        String first = scanner.next();
        String second = scanner.next();

        char[] firstArray = first.toCharArray();
        char[] secondArray = second.toCharArray();

        sortCharactersAscending(firstArray);
        sortCharactersAscending(secondArray);

        if (firstArray.length != secondArray.length) {
            System.out.println("NO");
            return;
        }

        for (int i = 0; i < firstArray.length; i++) {
            if (firstArray[i] != secondArray[i]) {
                System.out.println("NO");
                return;
            }
        }

        System.out.println("YES");
    }

    // Find k-th smallest element in array
    public static void findKthSmallestElement(Scanner scanner) {
        int size = scanner.nextInt();
        int[] values = new int[size];

        for (int i = 0; i < size; i++) {
            values[i] = scanner.nextInt();
        }

        int k = scanner.nextInt();

        sortNumbersAscending(values);

        System.out.println(values[k - 1]);
    }

    // Find median value of array
    public static void findMedianElement(Scanner scanner) {
        int size = scanner.nextInt();
        int[] values = new int[size];

        for (int i = 0; i < size; i++) {
            values[i] = scanner.nextInt();
        }

        sortNumbersAscending(values);

        System.out.println(values[size / 2]);
    }

    // Check if shipment is possible for given capacity
    public static boolean canDeliver(int[] weights, int days, int capacity) {
        int load = 0;
        int neededDays = 1;

        for (int w : weights) {
            if (load + w > capacity) {
                neededDays++;
                load = 0;
            }
            load += w;
        }

        return neededDays <= days;
    }

    // Find minimum shipping capacity using binary search
    public static int findMinimumShippingCapacity(int[] weights, int days) {
        int left = weights[0];
        int right = 0;

        for (int w : weights) {
            if (w > left) left = w;
            right += w;
        }

        while (left < right) {
            int mid = (left + right) / 2;

            if (canDeliver(weights, days, mid)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }

    // Execute shipping capacity calculation
    public static void calculateShippingCapacity(Scanner scanner) {
        int size = scanner.nextInt();
        int[] weights = new int[size];

        for (int i = 0; i < size; i++) {
            weights[i] = scanner.nextInt();
        }

        int days = scanner.nextInt();

        System.out.println(findMinimumShippingCapacity(weights, days));
    }

    // Main program entry
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== ADS ASSIGNMENT MENU ===");
        System.out.println("Choose a task:");
        System.out.println("1 - Check Anagram Strings");
        System.out.println("2 - Find K-th Smallest Element");
        System.out.println("3 - Find Median Element");
        System.out.println("4 - Calculate Minimum Shipping Capacity");
        System.out.print("Enter task number: ");

        int selectedTask = scanner.nextInt();

        System.out.println("\nEnter input data:");

        if (selectedTask == 1) {
            System.out.println("Enter two words:");
            checkAnagramStrings(scanner);
        } else if (selectedTask == 2) {
            System.out.println("Enter array size, numbers, then k:");
            findKthSmallestElement(scanner);
        } else if (selectedTask == 3) {
            System.out.println("Enter array size and numbers:");
            findMedianElement(scanner);
        } else if (selectedTask == 4) {
            System.out.println("Enter number of elements, array, then days:");
            calculateShippingCapacity(scanner);
        } else {
            System.out.println("Invalid task selected");
        }

        scanner.close();
    }
}