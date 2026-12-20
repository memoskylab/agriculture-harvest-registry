import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        HarvestTree tree = new HarvestTree();
        tree.testLinks();
    }

    static int readId(Scanner in) {
        while (true) {
            System.out.print("Batch ID : ");
            try {
                int id = Integer.parseInt(in.nextLine().trim());
                if (id > 0) return id;;
            } catch (NumberFormatException e) {
                // Fall through to the same retry message.
            }
            System.out.println("Invalid ID. Try again.");
        }
    }

    static String readCrop(Scanner in) {
        while(true) {
            System.out.print("Crop : ");
            String crop = in.nextLine().trim();
            if (!crop.isEmpty()) return crop;
            System.out.println("Crop required. Try again.");
        }
    }

    static double readWeight(Scanner in) {
        while (true) {
            System.out.print("Weight in kg : ");
            try{
                double kg = Double.parseDouble(in.nextLine().trim());
                if (Double.isFinite(kg) && kg > 0) return kg;
            } catch (NumberFormatException e) {
                // Ask again below.
            }
            System.out.println("Invalid weight. Try again.");
        }
    }
}