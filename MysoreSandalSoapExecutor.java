class MysoreSandalSoapExecutor{
    public static void main(String[] args){

        MysoreSandalSoap soap = new MysoreSandalSoap();

        soap.soapId = 201;
        soap.brand = "Mysore Sandal";
        soap.price = 60;
        soap.fragrance = "Sandalwood";
        soap.weight = 75;
        soap.manufacturer = "KSDL";
        soap.isNatural = true;
        soap.color = "Brown";
        soap.quantity = 10;

        soap.printSoapDetails();
    }
}