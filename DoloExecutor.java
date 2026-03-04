class DoloExecutor{
    public static void main(String[] args){

        Dolo dolo = new Dolo();

        dolo.tabletId = 1;
        dolo.tabletName = "Dolo 650";
        dolo.price = 30;
        dolo.isAvailable = true;

        dolo.manufacturer = "Micro Labs";
        dolo.dosage = 650;
        dolo.expiryDate = "12-2027";
        dolo.quantity = 20;
        dolo.prescriptionRequired = false;

        dolo.printTabletDetails();
    }
}