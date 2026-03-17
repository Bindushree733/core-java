class BedSheetExecutor {

    public static void main(String[] args) {

        BedSheet b = new BedSheet(
            1, 800, 5, 300, 100, 4, 2, 10,
            1.2, 900.0,
            "Bombay Dyeing", "Cotton", "Blue", "Floral", "Bedroom", "India",
            "Modern", "Soft", "High", "King Size"
        );

        b.display();
    }
}