package ru.netology;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] products = {"Молоко", "Хлеб", "Гречневая крупа"};
        int[] prices = {50, 14, 80};
        int[] selectedQuantities = new int[products.length];
        int totalSum = 0;

        System.out.println("Список возможных товаров для покупки:");
        for (int i = 0; i < products.length; i++) {
            System.out.println((i + 1) + ". " + products[i] + " " + prices[i] + " руб/шт");
        }
        System.out.println();

        while (true) {
            System.out.println("Выберите товар и количество или введите end");
            String input = scanner.nextLine();

            if (input.equals("end")) {
                break;
            }

            String[] parts = input.split(" ");

            int productNumber = Integer.parseInt(parts[0]);
            int productCount = Integer.parseInt(parts[1]);

            int arrayIndex = productNumber - 1;
            int currentPrice = prices[arrayIndex];

            selectedQuantities[arrayIndex] += productCount;

            totalSum += currentPrice * productCount;
        }

        System.out.println();
        System.out.println("Ваша корзина:");

        boolean hasItems = false;
        for (int i = 0; i < products.length; i++) {
            if (selectedQuantities[i] > 0) {
                hasItems = true;
                int itemTotal = selectedQuantities[i] * prices[i];
                System.out.println(products[i] + " " + selectedQuantities[i] + " шт " +
                        prices[i] + " руб/шт " + itemTotal + " руб в сумме");
            }
        }

        if (!hasItems) {
            System.out.println("Корзина пуста");
        } else {
            System.out.println("Итого " + totalSum + " руб");
        }

        scanner.close();
    }
}
