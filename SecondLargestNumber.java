public class SecondLargestNumber {

    public static void main(String[] args) {

        int[] arr = {10, 25, 45, 30, 60, 50};

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int num : arr) {

            if (num > largest) {
                secondLargest = largest;
                largest = num;
            }
            else if (num > secondLargest && num != largest) {
                secondLargest = num;
            }
        }

        System.out.println("Largest Number: " + largest);
        System.out.println("Second Largest Number: " + secondLargest);
    }
}
