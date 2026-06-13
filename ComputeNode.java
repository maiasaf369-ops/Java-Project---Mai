public class ComputeNode extends CloudResource {
    private final int cpuCores;
    private int allocatedRam;

    public ComputeNode(String resourceId, int cpuCores) {
        super(resourceId);
        this.cpuCores = cpuCores;
        this.allocatedRam = 0;
    }

    @Override
    public void allocateMemory(int gigabytes) {
        this.allocatedRam = gigabytes;
        System.out.println("Allocating " + gigabytes + " GB RAM for compute inference tasks.");
    }

    @Override
    public String generateHealthReport() {
        if (this.isActive) {
            return "Healthy (Cores: " + this.cpuCores + ", RAM: " + this.allocatedRam + " GB)";
        } else {
            return "Offline";
        }
    }

    @Override
    public int getUptime() {
        return 24;
    }
}