
package com.mycompany.app;

import java.util.ArrayList;
import java.util.List;

public class App {

    private static final String APP_NAME = "MyShop - Gestion des commandes";

    static class Product {
        String name;
        double price;

        Product(String name, double price) {
            this.name = name;
            this.price = price;
        }
    }

    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println("   " + APP_NAME);
        System.out.println("==================================");

        List<Product> products = new ArrayList<>();

        products.add(new Product("Ordinateur portable", 2500.00));
        products.add(new Product("Souris sans fil", 45.00));
        products.add(new Product("Clavier mécanique", 120.00));
        products.add(new Product("Écran 27 pouces", 650.00));

        double total = 0;

        System.out.println("\nListe des produits :\n");

        for (Product product : products) {
            System.out.printf("%-25s %8.2f DT%n",
                    product.name, product.price);
            total += product.price;
        }

        System.out.println("----------------------------------");
        System.out.printf("Total de la commande : %.2f DT%n", total);

        if (total >= 3000) {
            System.out.println("Statut : Livraison gratuite !");
        } else {
            System.out.println("Statut : Frais de livraison applicables.");
        }

        System.out.println("\nCommande traitée avec succès !");
        System.out.println("==================================");
    }
}
