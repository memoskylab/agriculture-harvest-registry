public class Node {
    final HarvestBatch batch;
    Node left;
    Node right;

    public Node(HarvestBatch batch) {
        this.batch = batch;
    }

    int id() {
        return batch.getBatchId();
    }
}
