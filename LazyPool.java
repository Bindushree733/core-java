class LazyPool{

	int poolId;
	String poolName;
	String waterType;
	double depth;
	int capacity;
	String safetyLevel;
	String section;
	boolean waveSystem;

	public void getLazyPoolDetails(){

		System.out.println("Pool Id: "+this.poolId);
		System.out.println("Pool Name: "+this.poolName);
		System.out.println("Water Type: "+this.waterType);
		System.out.println("Depth: "+this.depth);
		System.out.println("Capacity: "+this.capacity);
		System.out.println("Safety Level: "+this.safetyLevel);
		System.out.println("Section: "+this.section);
		System.out.println("Wave System: "+this.waveSystem);
	}
}