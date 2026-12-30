package Searching;

import java.util.Scanner;

public class LinearSearch<T> {

        public int search(T[] array, T target) {
            for (int i = 0; i < array.length; i++) {

                if (array[i].equals(target)) {
                    return i;
                }
            }

            return -1;
        }

        public static void main() {

            Scanner input = new Scanner(System.in);

            String[] ipAddresses = {
                    "192.168.1.15",
                    "192.168.1.10",
                    "192.168.1.25",
                    "192.168.1.12",
                    "192.168.1.20"
            };

            LinearSearch<String> obj = new LinearSearch<>();

            System.out.println("LINEAR SEARCH");

            System.out.print("Enter IP address: ");

            String target = input.nextLine();

            int position = obj.search(ipAddresses, target);

            if (position != -1) {

                System.out.println("\nDevice found!");
                System.out.println("IP Address: " + target);
                System.out.println("Position: " + (position + 1));

            } else {

                System.out.println("Device not found in the network");
            }

            input.close();
        }
    }
