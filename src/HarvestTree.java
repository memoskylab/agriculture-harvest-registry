public class HarvestTree {
    private Node root;

    public boolean insert(HarvestBatch batch) {
        if (root == null) {
            root = new Node(batch);
            return true;
        }
        return insert(root, batch);
    }

    // Follow one branch until we find an empty child or a duplicate.
    private boolean insert(Node node, HarvestBatch batch) {
        int id = batch.getBatchId();
        if (id == node.id()) return false;

        if (id < node.id()) {
            if (node.left != null) return insert(node.left, batch);
            node.left = new Node(batch);
        } else {
            if (node.right != null) return insert(node.right, batch);
            node.right = new Node(batch);
        }
        return true;
    }

    public HarvestBatch search(int id, StringBuilder path) {
        return search(root, id, path);
    }

    private HarvestBatch search(Node node, int id, StringBuilder path) {
        if (node == null) return null;

        // Record each visit before deciding whether to stop or move down.
        if (path.length() > 0) path.append(" -> ");
        path.append(node.id());
        if (id == node.id()) return node.batch;
        if (id < node.id()) return search(node.left, id, path);
        return search(node.right, id, path);
    }

    // All valid IDs fit in this range, so this visits the entire tree.
    public String listAll() {
        return listRange(1, Integer.MAX_VALUE);
    }

    public String listRange(int min, int max) {
        StringBuilder rows = new StringBuilder();
        appendInOrder(root, min, max, rows);
        return rows.toString();
    }

    private void appendInOrder(Node node, int min, int max, StringBuilder rows) {
        if (node == null) return;

        // Left, current, right gives ascending IDs. Skip branches outside the range.
        if (node.id() > min) appendInOrder(node.left, min, max, rows);
        if (node.id() >= min && node.id() <= max) {
            rows.append(String.format("%-10d  %-20s  %s%n",
                    node.id(), node.batch.getCropName(), node.batch.getWeightKg()));
        }
        if (node.id() < max) appendInOrder(node.right, min, max, rows);
    }

    public int count() {
        return count(root);
    }

    private int count(Node node) {
        if (node == null) return 0;
        // Include this node and every node in both subtrees.
        return 1 + count(node.left) + count(node.right);
    }

    public int height() {
        return height(root);
    }

    private int height(Node node) {
        if (node == null) return 0;
        // This level plus the longer branch below it.
        return 1 + Math.max(height(node.left), height(node.right));
    }

    public int countLeaves() {
        return countLeaves(root);
    }

    private int countLeaves(Node node) {
        if (node == null) return 0;
        if (node.left == null && node.right == null) return 1;
        return countLeaves(node.left) + countLeaves(node.right);
    }

    public int depth(int id) {
        return depth(root, id, 0);
    }

    private int depth(Node node, int id, int edges) {
        // Each move to a child adds one edge. A missing child ends a failed search.
        if (node == null) return -1;
        if (id == node.id()) return edges;
        if (id < node.id()) return depth(node.left, id, edges + 1);
        return depth(node.right, id, edges + 1);
    }
}
