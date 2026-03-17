class LazyPool {

    int poolId;
    String poolName;
    String waterType;
    double depth;
    int capacity;
    String safetyLevel;
    String section;
    boolean waveSystem;

    LazyPool(int poolId, String poolName, String waterType,
             double depth, int capacity, String safetyLevel,
             String section, boolean waveSystem) {

        this.poolId = poolId;
        this.poolName = poolName;
        this.waterType = waterType;
        this.depth = depth;
        this.capacity = capacity;
        this.safetyLevel = safetyLevel;
        this.section = section;
        this.waveSystem = waveSystem;
    }

    public void getLazyPoolDetails() {

        System.out.println("Pool Id: " + poolId);
        System.out.println("Pool Name: " + poolName);
        System.out.println("Water Type: " + waterType);
        System.out.println("Depth: " + depth);
        System.out.println("Capacity: " + capacity);
        System.out.println("Safety Level: " + safetyLevel);
        System.out.println("Section: " + section);
        System.out.println("Wave System: " + waveSystem);
    }
}