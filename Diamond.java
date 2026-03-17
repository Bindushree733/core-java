class Diamond {

    int diamondId;
    String diamondName;
    double carat;
    String color;
    String clarity;
    String originCountry;
    double price;
    boolean rare;

    Diamond(int diamondId, String diamondName, double carat,
            String color, String clarity, String originCountry,
            double price, boolean rare) {

        this.diamondId = diamondId;
        this.diamondName = diamondName;
        this.carat = carat;
        this.color = color;
        this.clarity = clarity;
        this.originCountry = originCountry;
        this.price = price;
        this.rare = rare;
    }

    public void getDiamondDetails() {

        System.out.println("Diamond Id: " + diamondId);
        System.out.println("Diamond Name: " + diamondName);
        System.out.println("Carat: " + carat);
        System.out.println("Color: " + color);
        System.out.println("Clarity: " + clarity);
        System.out.println("Origin Country: " + originCountry);
        System.out.println("Price: " + price);
        System.out.println("Rare: " + rare);
    }
}