class ECommerceExecutor {
    public static void main(String[] args){

        ECommerce ecommerce = new ECommerce();

        ecommerce.addProduct("Laptop");
        ecommerce.addProduct("Mobile Phone");
        ecommerce.addProduct("Headphones");
        ecommerce.addProduct("Smart Watch");
        ecommerce.addProduct("Tablet");
        ecommerce.addProduct("Camera");
        ecommerce.addProduct("Printer");
        ecommerce.addProduct("Keyboard");
        ecommerce.addProduct("Mouse");
        ecommerce.addProduct("Monitor");
        ecommerce.addProduct("Speaker");
        ecommerce.addProduct("Power Bank");
        ecommerce.addProduct("Charger");
        ecommerce.addProduct("USB Cable");
        ecommerce.addProduct("External Hard Drive");
        ecommerce.addProduct("SSD");
        ecommerce.addProduct("Router");
        ecommerce.addProduct("Projector");
        ecommerce.addProduct("Gaming Console");
        ecommerce.addProduct("Graphics Card");
        ecommerce.addProduct("Processor");
        ecommerce.addProduct("RAM");
        ecommerce.addProduct("Motherboard");
        ecommerce.addProduct("Cooling Fan");
        ecommerce.addProduct("Microphone");
        ecommerce.addProduct("Webcam");

        System.out.println("E-Commerce Product List:");
        ecommerce.getProducts();
    }
}