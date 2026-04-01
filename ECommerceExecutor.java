class ECommerceExecutor {

    public static void main(String[] args){

        ECommerce ecommerce = new ECommerce();

        ecommerce.addProduct("Monitor");
        ecommerce.addProduct("Laptop");
        ecommerce.addProduct("Projector");
        ecommerce.addProduct("Headphones");
        ecommerce.addProduct("Smart Watch");
        ecommerce.addProduct("Tablet");
        ecommerce.addProduct("Cooling Fan");
        ecommerce.addProduct("Camera");
        ecommerce.addProduct("Printer");
        ecommerce.addProduct("Keyboard");
        ecommerce.addProduct("Mouse");
        ecommerce.addProduct("Charger");
        ecommerce.addProduct("Microphone");
        ecommerce.addProduct("Speaker");
        ecommerce.addProduct("Power Bank");
        ecommerce.addProduct("Mobile Phone");
        ecommerce.addProduct("USB Cable");
        ecommerce.addProduct("External Hard Drive");
        ecommerce.addProduct("SSD");
        ecommerce.addProduct("Webcam");
        ecommerce.addProduct("Router");
        ecommerce.addProduct("Motherboard");
        ecommerce.addProduct("Gaming Console");
        ecommerce.addProduct("Graphics Card");
        ecommerce.addProduct("Processor");
        ecommerce.addProduct("RAM");

        System.out.println("E-Commerce Product List:");
        ecommerce.getProducts();

        int i = 5;
        String name = ecommerce.getProductByIndex(i);
        System.out.println("the product at index " + i + " is " + name);

        String product = "Laptop";
        int index = ecommerce.getIndexByProduct(product);
        System.out.println("the index at " + product + " is " + index);

       
        boolean updated = ecommerce.updateProduct("Laptop", "Gaming Laptop");
        System.out.println("Product updated: " + updated);

   
        boolean deleted = ecommerce.deleteProduct("Monitor");
        System.out.println("Product deleted: " + deleted);

     
        System.out.println("Final Product List:");
        ecommerce.getProducts();
		
		

        ECommerce ecommerce1 = new ECommerce();

        String products[] = {
            "Laptop", "Mobile", "Tablet", "Smartwatch", "Headphones",
            "Camera", "Printer", "Monitor", "Keyboard", "Mouse",
            "Speaker", "Router", "HardDisk", "Pendrive", "Charger",
            "PowerBank", "Television", "Refrigerator", "WashingMachine", "Microwave",
            "AirConditioner", "Fan", "IronBox", "Mixer", "Toaster", "VacuumCleaner"
        };

        ecommerce1.createProductNames(products, 26);
        ecommerce1.getProductNames();
    }
}