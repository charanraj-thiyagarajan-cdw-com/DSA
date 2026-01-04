package patterns;

import java.util.Scanner;

public class ChristmasTree {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the number of layers: ");
            int layers = scanner.nextInt();
            System.out.print("Enter the height of each layer: ");
            int layerHeight = scanner.nextInt();

            int maxWidth = (layers - 1) * 4 + (2 * layerHeight - 1);

            for (int layer = 0; layer < layers; layer++) {
                int startWidth = layer * 4 + 1;
                for (int i = 0; i < layerHeight; i++) {
                    int stars = startWidth + 2 * i;
                    int spaces = (maxWidth - stars) / 2;

                    for (int j = 0; j < spaces; j++) {
                        System.out.print(" ");
                    }
                    for (int j = 0; j < stars; j++) {
                        System.out.print("*");
                    }
                    System.out.println();
                }
            }
            for (int i = 0; i < layers; i++) {
                int spaces = (maxWidth - 3) / 2;
                for (int j = 0; j < spaces; j++) {
                    System.out.print(" ");
                }
                for (int j = 0; j < 3; j++) {
                    System.out.print("*");
                }
                System.out.println();
            }
        }
    }
}
