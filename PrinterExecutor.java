class PrinterExecutor {
    public static void main(String[] args) {

        boolean ref = Printer.onOrOff();
        System.out.println("The Printer connected is: " + ref);

        int quality;

        quality = Printer.increaseQuality();
        System.out.println("Print Quality: " + quality);
        quality = Printer.increaseQuality();
        System.out.println("Print Quality: " + quality);
        quality = Printer.increaseQuality();
        System.out.println("Print Quality: " + quality);
        quality = Printer.increaseQuality();
        System.out.println("Print Quality: " + quality);
        quality = Printer.increaseQuality();
        System.out.println("Print Quality: " + quality);
        quality = Printer.increaseQuality();
        System.out.println("Print Quality: " + quality);
        quality = Printer.increaseQuality();
        System.out.println("Print Quality: " + quality);
        quality = Printer.increaseQuality();
        System.out.println("Print Quality: " + quality);

        boolean off = Printer.onOrOff();
        System.out.println("The Printer connected is: " + off);
    }
}
