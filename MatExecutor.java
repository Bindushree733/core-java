class MatExecutor{
    public static void main(String[] args){

        Mat mat = new Mat();

        mat.matId = 10;
        mat.type = "Yoga Mat";
        mat.color = "Blue";
        mat.price = 800;

        mat.brand = "Nike";
        mat.length = 180;
        mat.width = 60;
        mat.isWaterproof = true;

        mat.printMatDetails();
    }
}