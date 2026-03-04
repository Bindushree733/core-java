class ColinExecutor{
    public static void main(String[] args){

        Colin colin = new Colin();

        colin.productId = 11;
        colin.brand = "Colin Glass Cleaner";
        colin.price = 95.50;
        colin.isAvailable = true;
        colin.quantity = 5;
        colin.fragrance = "Lemon";
        colin.bottleSize = 500;

        colin.printColinDetails();
    }
}