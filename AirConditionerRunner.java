class AirConditionerRunner {
    public static void main(String[] args) {

        AirConditioner ac1 = new AirConditioner();
        ac1.brand = "LG";
        ac1.model = "LG123";
        ac1.price = 45000;
        ac1.type = "Split";
        ac1.weight = 28.5;
        ac1.colors = new String[]{"White","Silver"};
        ac1.warranty = 2;
        ac1.working = true;

        AirConditioner ac2 = new AirConditioner();
        ac2.brand = "Samsung";
        ac2.model = "SM456";
        ac2.price = 42000;
        ac2.type = "Window";
        ac2.weight = 30;
        ac2.colors = new String[]{"White","Grey"};
        ac2.warranty = 3;
        ac2.working = true;

        AirConditioner ac3 = new AirConditioner();
        ac3.brand = "Voltas";
        ac3.model = "VT789";
        ac3.price = 38000;
        ac3.type = "Split";
        ac3.weight = 27;
        ac3.colors = new String[]{"White","Blue"};
        ac3.warranty = 2;
        ac3.working = true;

        AirConditioner ac4 = new AirConditioner();
        ac4.brand = "Daikin";
        ac4.model = "DK321";
        ac4.price = 52000;
        ac4.type = "Split";
        ac4.weight = 29;
        ac4.colors = new String[]{"White","Gold"};
        ac4.warranty = 5;
        ac4.working = true;

        System.out.println(ac1.brand + " " + ac1.model + " " + ac1.price);
        for(String color : ac1.colors){
            System.out.println(color);
        }

        System.out.println(ac2.brand + " " + ac2.model + " " + ac2.price);
        for(String color : ac2.colors){
            System.out.println(color);
        }

        System.out.println(ac3.brand + " " + ac3.model + " " + ac3.price);
        for(String color : ac3.colors){
            System.out.println(color);
        }

        System.out.println(ac4.brand + " " + ac4.model + " " + ac4.price);
        for(String color : ac4.colors){
            System.out.println(color);
        }
    }
}