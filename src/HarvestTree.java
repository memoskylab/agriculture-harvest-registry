public class HarvestTree {
    private Node root;

    public void testLinks() {
        root = new Node(new HarvestBatch(50, "Rice", 120.5));
        root.left = new Node(new HarvestBatch(30, "Maize", 85.0));
        root.right = new Node(new HarvestBatch(30,"Mango",64.0));
        System.out.println("Root " + root.id());
        System.out.println("Left " + root.left.id());
        System.out.println("Right " + root.right.id());
        System.out.println(root.left.left == null);
    }
}
