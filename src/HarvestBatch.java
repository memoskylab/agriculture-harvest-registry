public class HarvestBatch {
    private final int batchId;
    private final String cropName;
    private final double weightKg;

    public HarvestBatch(int batchId, String cropName, double weightKg) {
        this.batchId = batchId;
        this.cropName = cropName;
        this.weightKg = weightKg;
    }

    public int getBatchId() { return batchId; }
    public String getCropName() { return cropName; }
    public double getWeightKg() { return weightKg; }

    @Override
    public String toString() {
        return "Batch ID: " + batchId + "\nCrop: " + cropName + "\nWeight: " + weightKg + " kg";
    }
}
