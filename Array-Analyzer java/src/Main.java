public class Main {

    // Function that analyzes an array based on difference logic
    public static long[] analyzeArray(long[] arr) {
        long[] result = new long[arr.length];

        for (int i = 0; i < arr.length; i++) {
            long counter = 0;

            for (int j = 0; j < i; j++) {
                long diff = Math.abs(arr[i] - arr[j]);

                if (arr[j] > arr[i]) {
                    counter -= diff;
                } else {
                    counter += diff;
                }
            }

            result[i] = counter;
        }

        return result;
    }

    public static void main(String[] args) {
        long[] input = {5, 3, 8, 2};
        long[] output = analyzeArray(input);

        System.out.println("Input Array:");
        for (long x : input) System.out.print(x + " ");

        System.out.println("\n\nOutput Array:");
        for (long x : output) System.out.print(x + " ");

        System.out.println("\n\nProgram Completed.");
    }
}
