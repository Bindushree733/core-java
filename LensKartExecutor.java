class LensKartExecutor {

    public static void main(String[] args) {

        LensKart l1 = new LensKart(1, "LensKart Bangalore", "Bangalore", 20, "Peyush Bansal", "Eyewear", 5000000, 5,
                new Frame(101, "RayBan", "Full Rim", "Metal", "Black", 3500, "Medium", "Rectangle"));

        LensKart l2 = new LensKart(2, "LensKart Delhi", "Delhi", 18, "Peyush Bansal", "Eyewear", 4200000, 4,
                new Frame(102, "Vincent Chase", "Half Rim", "Metal", "Silver", 2200, "Medium", "Oval"));

        LensKart l3 = new LensKart(3, "LensKart Mumbai", "Mumbai", 25, "Peyush Bansal", "Eyewear", 6500000, 5,
                new Frame(103, "Oakley", "Full Rim", "Plastic", "Blue", 4500, "Large", "Square"));

        LensKart l4 = new LensKart(4, "LensKart Chennai", "Chennai", 15, "Peyush Bansal", "Eyewear", 3800000, 4,
                new Frame(104, "Titan Eye", "Full Rim", "Metal", "Gold", 2800, "Medium", "Round"));

        LensKart l5 = new LensKart(5, "LensKart Hyderabad", "Hyderabad", 16, "Peyush Bansal", "Eyewear", 3600000, 4,
                new Frame(105, "Fastrack", "Full Rim", "Plastic", "Red", 1800, "Small", "Rectangle"));

        l1.getFrameDetails();
        l2.getFrameDetails();
        l3.getFrameDetails();
        l4.getFrameDetails();
        l5.getFrameDetails();
    }
}