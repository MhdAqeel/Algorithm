public class InsertionSort {
    public static void main(String[] args) {
        int[] input = {9,5,2,1,6,3,4,7,8};

        for (int i = 1; i < input.length; i++) {
            int key = input[i];
            int j = i - 1;
            while (j >= 0 && input[j] > key) {
                input[j + 1] = input[j];
                j--;
            }
            input[j + 1] = key;
        }

        for (int j = 0; j < input.length; j++) {
            System.out.print(" " + input[j] + " ");
        }
    }
}