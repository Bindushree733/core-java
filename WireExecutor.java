class WireExecutor {

    public static void main(String[] args) {

        Wire w = new Wire(
            1, 500, 100, 5, 200, 2, 220, 10,
            1.5, 0.02,
            "Polycab", "Copper", "Red", "PVC", "Electrical", "India",
            "Yes", "High", "Flexible", "Rubber"
        );

        w.display();
    }
}