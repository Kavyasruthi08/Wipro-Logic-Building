package logicbuilding;

public class Problem5 {

    public static void main(String[] args) {

        int[] array = {10, 25, 5, 2, 35};

        System.out.println("Original Array:");

        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }

        for (int i = 0; i < array.length - 1; i++) {

            for (int j = 0; j < array.length - 1 - i; j++) {

                if (array[j] > array[j + 1]) {

                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;

                }
            }
        }

        System.out.println("\nSorted Array:");
        System.out.println("URK23CS1252");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
    }
}