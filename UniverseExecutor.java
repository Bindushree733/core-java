class UniverseExecutor {

    public static void main(String[] args) {

        Universe u1 = new Universe(1, "Observable Universe", "Milky Way", 13.8,
                "Edwin Hubble", 200000000000L, "Big Bang", 5,
                new Earth(101, "Earth", 6371, 5.972, "Nitrogen-Oxygen", 7, 9.8, true));

        Universe u2 = new Universe(2, "Observable Universe", "Milky Way", 13.8,
                "Edwin Hubble", 200000000000L, "Big Bang", 5,
                new Earth(102, "Earth", 6371, 5.972, "Nitrogen-Oxygen", 7, 9.8, true));

        Universe u3 = new Universe(3, "Observable Universe", "Milky Way", 13.8,
                "Edwin Hubble", 200000000000L, "Big Bang", 5,
                new Earth(103, "Earth", 6371, 5.972, "Nitrogen-Oxygen", 7, 9.8, true));

        Universe u4 = new Universe(4, "Observable Universe", "Milky Way", 13.8,
                "Edwin Hubble", 200000000000L, "Big Bang", 5,
                new Earth(104, "Earth", 6371, 5.972, "Nitrogen-Oxygen", 7, 9.8, true));

        Universe u5 = new Universe(5, "Observable Universe", "Milky Way", 13.8,
                "Edwin Hubble", 200000000000L, "Big Bang", 5,
                new Earth(105, "Earth", 6371, 5.972, "Nitrogen-Oxygen", 7, 9.8, true));

        u1.getEarthDetails();
        u2.getEarthDetails();
        u3.getEarthDetails();
        u4.getEarthDetails();
        u5.getEarthDetails();
    }
}