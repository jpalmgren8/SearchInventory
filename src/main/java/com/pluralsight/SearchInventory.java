package com.pluralsight;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class SearchInventory {
    public static void main(String[] args) {

        ArrayList<Products> inventory = getInventory();

        Scanner scanner = new Scanner(System.in);

        menu();

        for (int i = 0; i < inventory.size(); i++) {
            Products p = inventory.get(i);
            System.out.printf("id: %d %s - Price: $%.2f\n",
                    p.getId(), p.getName(), p.getPrice());
        }

    }

    public static ArrayList<Products> getInventory() {

        ArrayList<Products> inventory = new ArrayList<Products>();

//        inventory.add(new Products(1,"bread",6.25));
//        inventory.add(new Products(2,"butter",2.75));
//        inventory.add(new Products(3,"bananas",4));
//        inventory.add(new Products(4,"eggs",8));
//        inventory.add(new Products(5,"cheese",5.50));

        try {
            FileReader fileReader = new FileReader("src/main/resources/inventory.csv");
            BufferedReader bufReader = new BufferedReader(fileReader);

//            FileWriter fileWriter = new FileWriter("");
//            BufferedWriter bufWriter = new BufferedWriter(fileWriter);

            String input;

            while((input = bufReader.readLine()) !=null) {
                String[] itemParts = input.split("[|]");

                int id = Integer.parseInt(itemParts[0]);
                String name = itemParts[1];
                double price = Double.parseDouble(itemParts[2]);

                inventory.add(new Products(id, name, price));
            }

            bufReader.close();


        } catch(Exception e) {
            e.printStackTrace();
        }

        return inventory;

    }

    public static void idSearch() {

    }

//    public static ArrayList<Products> sortPrice() {
//        ArrayList<Products> inventory = new ArrayList<Products>();
//
//        for (Products products : p) {
//
//        }
//    }

    public  static void addProduct () {

        ArrayList<Products> inventory = new ArrayList<Products>();

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("Enter a product id: ");
            int id = scanner.nextInt();

            System.out.print("Enter a product id: ");
            String name = scanner.nextLine();

            System.out.print("Enter a product id: ");
            double price = scanner.nextDouble();

            inventory.add(new Products(id, name, price));

            //
        }
    }

    public static void menu() {

            System.out.println("What do you want to do? \n" +
                    "1- List all products \n" +
                    "2- Lookup a product by its id \n" +
                    "3- Find all products within a price range \n" +
                    "4- Add a new product \n" +
                    "5- Quit the application \n" +
                    "Enter a number: ");

            menuSelect();
    }

    public static void menuSelect() {

        ArrayList<Products> inventory = new ArrayList<Products>();

        Scanner scanner = new Scanner(System.in);

        int userOption = scanner.nextInt();
        scanner.nextLine();

        switch (userOption) {
            case 1:
                getInventory();
                break;
            case 2:
                idSearch();
                break;
            case 3:
//                sortPrice();
                break;
            case 4:
                addProduct();
                break;
            case 5:
                System.out.println("Closing application...");
                System.exit(0);
                break;
        }

        System.out.println("\n Press enter to continue");
        scanner.nextLine();
    }

}
