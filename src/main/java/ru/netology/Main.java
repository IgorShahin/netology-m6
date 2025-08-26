package ru.netology;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] products = {"Молоко", "Хлеб", "Гречневая крупа"};
        int[] prices = {50, 14, 80};
        int[] basket = new int[products.length];

        System.out.println("Список возможных товаров для покупки:");
        for (int i = 0; i < products.length; i++) {
            System.out.println((i + 1) + ". " + products[i] + " " + prices[i] + " руб/шт");
        }

        while (true) {
            System.out.println("Выберите товар и количество или введите end");
            String input = scanner.nextLine().trim();

            if ("end".equalsIgnoreCase(input)) {
                break;
            }

            String[] parts = input.split(" ");
            if (parts.length != 2) {
                System.out.println("Некорректный ввод! Нужно указать номер и количество, например: 1 2");
                continue;
            }

            if (!parts[0].matches("\\d+") || !parts[1].matches("\\d+")) {
                System.out.println("Ошибка: нужно вводить только числа!");
                continue;
            }

            int productNumber = Integer.parseInt(parts[0]) - 1;
            int productCount = Integer.parseInt(parts[1]);

            if (productNumber < 0 || productNumber >= products.length || productCount <= 0) {
                System.out.println("Некорректный номер продукта или количество!");
                continue;
            }

            basket[productNumber] += productCount;
        }

        System.out.println("\nВаша корзина:");
        int total = 0;
        for (int i = 0; i < basket.length; i++) {
            if (basket[i] > 0) {
                int itemTotal = basket[i] * prices[i];
                System.out.println(products[i] + " " + basket[i] + " шт " +
                        prices[i] + " руб/шт " + itemTotal + " руб в сумме");
                total += itemTotal;
            }
        }
        System.out.println("Итого: " + total + " руб");

        scanner.close();
    }
}
