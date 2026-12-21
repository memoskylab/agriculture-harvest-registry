import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        HarvestTree tree = new HarvestTree();
        loadSamples(tree);
        Scanner in = new Scanner(System.in);

        while (true) {
            printMenu();
            String choice = in.nextLine().trim();
            switch (choice) {
                case "1" -> insertBatch(in, tree);
                case "2" -> searchBatch(in, tree);
                case "3" -> printTable(tree.listAll());
                case "4" -> System.out.println("Total batches: " + tree.count());
                case "5" -> findRange(in, tree);
                case "6" -> System.out.println("Tree height (levels): " + tree.height());
                case "7" -> System.out.println("Leaf nodes: " + tree.countLeaves());
                case "8" -> showDepth(in, tree);
                case "0" -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice. Enter 0 to 8.");
            }
        }
    }

    static void loadSamples(HarvestTree tree) {
        tree.insert(new HarvestBatch(50, "Rice", 120.5));
        tree.insert(new HarvestBatch(30, "Maize", 85.0));
        tree.insert(new HarvestBatch(70, "Mango", 64.0));
        tree.insert(new HarvestBatch(20, "Tomato", 40.0));
        tree.insert(new HarvestBatch(40, "Okra", 28.0));
        tree.insert(new HarvestBatch(60, "Chilli", 32.5));
        tree.insert(new HarvestBatch(80, "Papaya", 90.0));
    }

    static void printMenu() {
        System.out.print("""

                ========================================
                     AGRICULTURAL HARVEST REGISTRY
                ========================================

                1. Insert batch
                2. Search with path
                3. List all batches
                4. Count batches
                5. Find ID range
                6. Tree height
                7. Count leaves
                8. Batch depth
                0. Exit

                ========================================
                Choice >\s""");
    }

    static void insertBatch(Scanner in, HarvestTree tree) {
        int id = readId(in, "Batch ID");
        String crop = readCrop(in);
        double weight = readWeight(in);
        if (tree.insert(new HarvestBatch(id, crop, weight))) {
            System.out.println("Batch " + id + " inserted.");
        } else {
            System.out.println("Duplicate ID. Batch " + id + " is unchanged.");
        }
    }

    static void searchBatch(Scanner in, HarvestTree tree) {
        int id = readId(in, "Batch ID");
        StringBuilder path = new StringBuilder();
        HarvestBatch batch = tree.search(id, path);
        System.out.println("Path: " + path);
        if (batch == null) {
            System.out.println("Batch " + id + " not found.");
        } else {
            System.out.println(batch);
        }
    }

    static void findRange(Scanner in, HarvestTree tree) {
        int min = readId(in, "Minimum ID");
        int max = readId(in, "Maximum ID");
        if (min > max) {
            System.out.println("Invalid range. Minimum ID exceeds maximum ID.");
            return;
        }
        printTable(tree.listRange(min, max));
    }

    static void printTable(String rows) {
        if (rows.isEmpty()) {
            System.out.println("No matching batches.");
            return;
        }
        System.out.printf("%-10s  %-20s  %s%n", "Batch ID", "Crop", "Weight (kg)");
        System.out.print(rows);
    }

    static void showDepth(Scanner in, HarvestTree tree) {
        int id = readId(in, "Batch ID");
        int depth = tree.depth(id);
        if (depth == -1) {
            System.out.println("Batch " + id + " not found.");
        } else {
            System.out.println("Depth of batch " + id + ": " + depth);
        }
    }

    static int readId(Scanner in, String label) {
        while (true) {
            System.out.print(label + " > ");
            try {
                int id = Integer.parseInt(in.nextLine().trim());
                if (id > 0) return id;
            } catch (NumberFormatException e) {
                // Fall through to the same retry message.
            }
            System.out.println("Invalid ID. Enter a positive integer.");
        }
    }

    static String readCrop(Scanner in) {
        while (true) {
            System.out.print("Crop > ");
            String crop = in.nextLine().strip();
            if (crop.matches("[\\p{L} ]+")) return crop;
            System.out.println("Invalid crop. Enter letters and spaces only.");
        }
    }

    static double readWeight(Scanner in) {
        while (true) {
            System.out.print("Weight in kg > ");
            try {
                double kg = Double.parseDouble(in.nextLine().trim());
                if (Double.isFinite(kg) && kg > 0) return kg;
            } catch (NumberFormatException e) {
                // Ask again below.
            }
            System.out.println("Invalid weight. Enter a positive, finite number.");
        }
    }
}
