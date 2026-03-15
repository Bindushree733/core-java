class Earth{

	int earthId;
	String planetName;
	double radius;
	double mass;
	String atmosphere;
	int continents;
	double gravity;
	boolean lifeExists;

	public void getEarthDetails(){

		System.out.println("Earth Id: "+this.earthId);
		System.out.println("Planet Name: "+this.planetName);
		System.out.println("Radius: "+this.radius);
		System.out.println("Mass: "+this.mass);
		System.out.println("Atmosphere: "+this.atmosphere);
		System.out.println("Continents: "+this.continents);
		System.out.println("Gravity: "+this.gravity);
		System.out.println("Life Exists: "+this.lifeExists);
	}
}