class MusicInstrument {

    int instrumentId;
    String instrumentName;
    String type;
    String material;
    String originCountry;
    int weight;
    double price;
    boolean electric;

    MusicInstrument(int instrumentId, String instrumentName, String type,
                    String material, String originCountry, int weight,
                    double price, boolean electric) {

        this.instrumentId = instrumentId;
        this.instrumentName = instrumentName;
        this.type = type;
        this.material = material;
        this.originCountry = originCountry;
        this.weight = weight;
        this.price = price;
        this.electric = electric;
    }

    public void getMusicInstrumentDetails() {

        System.out.println("Instrument Id: " + instrumentId);
        System.out.println("Instrument Name: " + instrumentName);
        System.out.println("Type: " + type);
        System.out.println("Material: " + material);
        System.out.println("Origin Country: " + originCountry);
        System.out.println("Weight: " + weight);
        System.out.println("Price: " + price);
        System.out.println("Electric: " + electric);
    }
}