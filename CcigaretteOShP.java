import java.io.*;
import java.util.*;

public class CcigaretteOShP {
    static String[] orders = new String[100];
    static int total = 0;
    static Scanner sc = new Scanner(System.in);
    static String fileName = "records.txt";

    public static void main(String[] args) throws Exception {
        loadData();
        System.out.print("Age Pls: ");
        if (sc.nextInt() < 18) {
            System.out.println("You're under Age!");
            return;
        }

        while (true) {
            System.out.print("Select Choices (1.AddOrder 2.viewOrders 3.editOrder 4.delete Order): ");
            int choice = sc.nextInt();
            if (choice == 1) addOrder();
            else if (choice == 2) viewOrders();
            else if (choice == 3) editOrder();
            else if (choice == 4) deleteOrder();
            else if (choice == 5) break;
        }
    }

    static void addOrder() throws Exception {
        System.out.println("$elect Ccigarette ");
        System.out.println("1. Marlboro Red - P10");
        System.out.println("2. Marlboro Blue - P8");
        System.out.println("3. Ragadag R3d - P5");
        System.out.println("4. Mighty M3nthol - P7");
        System.out.print("Choice: ");
        int brandproduct = sc.nextInt();

        String item = "";
        switch (brandproduct) {
            case 1 -> item = "Marlboro Red (P10)";
            case 2 -> item = "Marlboro Blue (P8)";
            case 3 -> item = "Ragadag R3d (P5)";
            case 4 -> item = "Mighty M3nthol (P7)";
            default -> { System.out.println("Invalid!"); return; }
        }

        System.out.println("1. Select Per Stick  2. Per Box");
        System.out.print("Size: ");
        int size = sc.nextInt();
        String type = (size == 1) ? "Stick" : "Box";

        orders[total++] = item + " - " + type;
        saveData();
        System.out.println("Your order been added successfully!");
    }

    static void viewOrders() {
        if (total == 0) System.out.println("There's no records release!");
        for (int i = 0; i < total; i++) {
            System.out.println(i + ". " + orders[i]);
        }
    }

    static void editOrder() throws Exception {
        viewOrders();
        System.out.print("ID to Edit: ");
        int id = sc.nextInt();
        if (id < total) {
            System.out.print("New details: ");
            sc.nextLine();
            orders[id] = sc.nextLine();
            saveData();
        }
    }

    static void deleteOrder() throws Exception {
        viewOrders();
        System.out.print("ID to Delete: ");
        int id = sc.nextInt();
        if (id < total) {
            for (int i = id; i < total - 1; i++) {
                orders[i] = orders[i + 1];
            }
            total--;
            saveData();
        }
    }

    static void saveData() throws Exception {
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            for (int i = 0; i < total; i++) writer.println(orders[i]);
        }
    }

    static void loadData() throws Exception {
        File f = new File(fileName);
        if (!f.exists()) return;
        try (Scanner fileScanner = new Scanner(f)) {
            while (fileScanner.hasNextLine()) {
                orders[total++] = fileScanner.nextLine();
            }
        }
    }
}