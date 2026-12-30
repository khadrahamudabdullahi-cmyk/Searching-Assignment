package Searching;

import java.util.Scanner;

public class BinarySearch<T extends Comparable<T>> {

    public int search(T[] array, T target) {

        int first = 0;
        int last = array.length - 1;

        while (first <= last) {

            int middle = (first + last) / 2;

            int result = array[middle].compareTo(target);

            if (result == 0) {

                return middle;

            } else if (result < 0) {

                first = middle + 1;

            } else {

                last = middle - 1;
            }
        }

        return -1;
    }

    public static void main() {

        Scanner input = new Scanner(System.in);

        Integer[] ports = {
                21, 22, 25, 53, 80,
                110, 143, 443, 3306
        };

        BinarySearch<Integer> obj = new BinarySearch<>();

        System.out.println("BINARY SEARCH");

        System.out.print("Enter port number: ");

        int target = input.nextInt();

        int position = obj.search(ports, target);

        if (position != -1) {

            System.out.println("\nPort found!");
            System.out.println("Port Number: " + target);
            System.out.println("Position: " + (position + 1));

        } else {

            System.out.println("Port not found");
        }

        input.close();
    }
}