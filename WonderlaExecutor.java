class WonderlaExecutor {

    public static void main(String[] args) {

        Wonderla w1 = new Wonderla(1, "Wonderla Bangalore", "Bangalore", 60, "V-Guard", "2005", 1200, 5,
                new LazyPool(101, "Blue River", "Fresh", 4.5, 200, "High", "Water Park", true));

        Wonderla w2 = new Wonderla(2, "Wonderla Kochi", "Kochi", 55, "V-Guard", "2000", 1100, 5,
                new LazyPool(102, "Aqua Flow", "Fresh", 4.0, 180, "High", "Water Zone", true));

        Wonderla w3 = new Wonderla(3, "Wonderla Hyderabad", "Hyderabad", 50, "V-Guard", "2016", 1150, 4,
                new LazyPool(103, "River Glide", "Fresh", 4.2, 170, "High", "Wave Zone", true));

        Wonderla w4 = new Wonderla(4, "Wonderla Chennai", "Chennai", 48, "V-Guard", "2023", 1250, 4,
                new LazyPool(104, "Crystal Pool", "Fresh", 3.8, 160, "High", "Water Section", true));

        Wonderla w5 = new Wonderla(5, "Wonderla Mysore", "Mysore", 40, "V-Guard", "2022", 1000, 4,
                new LazyPool(105, "Wave River", "Fresh", 3.5, 150, "Medium", "Kids Zone", true));

        w1.getLazyPoolDetails();
        w2.getLazyPoolDetails();
        w3.getLazyPoolDetails();
        w4.getLazyPoolDetails();
        w5.getLazyPoolDetails();
    }
}