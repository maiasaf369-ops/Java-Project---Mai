public class Main {
    public static void main(String[] args) {
        // 1. System Configurations
        System.out.println("Region: " + DatacenterConfig.DEFAULT_REGION);
        DatacenterConfig.printSop();
        System.out.println(); 

        // 2. Resource Instantiation
        ComputeNode node1 = new ComputeNode("C-01", 16);
        DatabaseNode node2 = new DatabaseNode("DB-01", 500);

        // 3. Power Activation Sequence
        node1.togglePower();
        node2.togglePower();
        System.out.println(); 

        // 4. Memory Allocation Sequence
        node1.allocateMemory(32);
        node2.allocateMemory(32);
        System.out.println(); 

        // 5. Status & Telemetry Output
        System.out.println("Compute Node Status: " + node1.generateHealthReport());
        System.out.println("Database Node Status: " + node2.generateHealthReport());
    }
}