
class FiberRunner {
    public static void main(String[] args) {

        Fiber f1 = new Fiber();
        f1.name = "Optical Fiber";
        f1.length = 10.5;
        f1.vendors = new String[]{"VendorA","VendorB"};

        Fiber f2 = new Fiber();
        f2.name = "Plastic Fiber";
        f2.length = 8.2;
        f2.vendors = new String[]{"VendorC","VendorD"};

        Fiber f3 = new Fiber();
        f3.name = "Glass Fiber";
        f3.length = 12.3;
        f3.vendors = new String[]{"VendorE","VendorF"};

        Fiber f4 = new Fiber();
        f4.name = "Hybrid Fiber";
        f4.length = 9.4;
        f4.vendors = new String[]{"VendorG","VendorH"};

        System.out.println("Fiber 1: " + f1.name + " " + f1.length);
        for(String vendor : f1.vendors){
            System.out.println(vendor);
        }

        System.out.println("Fiber 2: " + f2.name + " " + f2.length);
        for(String vendor : f2.vendors){
            System.out.println(vendor);
        }

        System.out.println("Fiber 3: " + f3.name + " " + f3.length);
        for(String vendor : f3.vendors){
            System.out.println(vendor);
        }

        System.out.println("Fiber 4: " + f4.name + " " + f4.length);
        for(String vendor : f4.vendors){
            System.out.println(vendor);
        }
    }
}