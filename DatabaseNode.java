public class DatabaseNode extends CloudResource {
    private final int storageCapacityGb;
    private int allocatedRam;

    public DatabaseNode(String resourceId, int storageCapacityGb) {
        super(resourceId);
        this.storageCapacityGb = storageCapacityGb;
        this.allocatedRam = 0;
    }

    @Override
    public void allocateMemory(int gigabytes) {
        this.allocatedRam = gigabytes;
        System.out.println("Reserving " + gigabytes + " GB RAM for database indexing.");
    }

    @Override
    public String generateHealthReport() {
        if (this.isActive) {
            return "DB Status: Online and Indexing (Capacity: " + this.storageCapacityGb + " GB, RAM: " + this.allocatedRam + " GB)";
        } else {
            return "Database Offline";
        }
    }

    @Override
    public int getUptime() {
        return 48;
    }
}