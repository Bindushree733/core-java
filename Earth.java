class Earth {

    int earthId;
    String planetName;
    double radius;
    double mass;
    String atmosphere;
    int continents;
    double gravity;
    boolean lifeExists;

    Earth(int earthId, String planetName, double radius,
          double mass, String atmosphere,
          int continents, double gravity, boolean lifeExists) {

        this.earthId = earthId;
        this.planetName = planetName;
        this.radius = radius;
        this.mass = mass;
        this.atmosphere = atmosphere;
        this.continents = continents;
        this.gravity = gravity;
        this.lifeExists = lifeExists;
    }

    public void getEarthDetails() {

        System.out.println("Earth Id: " + earthId);
        System.out.println("Planet Name: " + planetName);
        System.out.println("Radius: " + radius);
        System.out.println("Mass: " + mass);
        System.out.println("Atmosphere: " + atmosphere);
        System.out.println("Continents: " + continents);
        System.out.println("Gravity: " + gravity);
        System.out.println("Life Exists: " + lifeExists);
    }
}