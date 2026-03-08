class PenDriveRunner {
    public static void main(String[] args) {

        PenDrive p1 = new PenDrive();
        p1.brand = "SanDisk";
        p1.capacity = 64;
        p1.price = 650;
        p1.type = "USB 3.0";
        p1.working = true;
        p1.colors = new String[]{"Black","Red"};
        p1.compatibleDevices = new String[]{"Laptop","Desktop"};
        p1.vendors = new String[]{"Amazon","Flipkart"};

        PenDrive p2 = new PenDrive();
        p2.brand = "HP";
        p2.capacity = 32;
        p2.price = 450;
        p2.type = "USB 2.0";
        p2.working = true;
        p2.colors = new String[]{"Silver","Black"};
        p2.compatibleDevices = new String[]{"Laptop","TV"};
        p2.vendors = new String[]{"Reliance","Croma"};

        System.out.println(p1.brand + " " + p1.capacity + "GB " + p1.price);
        for(String c : p1.colors){
            System.out.println(c);
        }
        for(String d : p1.compatibleDevices){
            System.out.println(d);
        }
        for(String v : p1.vendors){
            System.out.println(v);
        }

        System.out.println(p2.brand + " " + p2.capacity + "GB " + p2.price);
        for(String c : p2.colors){
            System.out.println(c);
        }
        for(String d : p2.compatibleDevices){
            System.out.println(d);
        }
        for(String v : p2.vendors){
            System.out.println(v);
        }
    }
}