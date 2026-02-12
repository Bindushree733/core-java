class ACExecutor {
    public static void main(String[] args) {

        boolean ref = AC.onOrOff();
        System.out.println("The AC connected is: " + ref);

        int temp;

        temp = AC.decreaseTemperature();
        System.out.println("Temperature: " + temp);
        temp = AC.decreaseTemperature();
        System.out.println("Temperature: " + temp);
        temp = AC.decreaseTemperature();
        System.out.println("Temperature: " + temp);
        temp = AC.decreaseTemperature();
        System.out.println("Temperature: " + temp);
        temp = AC.decreaseTemperature();
        System.out.println("Temperature: " + temp);
        temp = AC.decreaseTemperature();
        System.out.println("Temperature: " + temp);
        temp = AC.decreaseTemperature();
        System.out.println("Temperature: " + temp);
        temp = AC.decreaseTemperature();
        System.out.println("Temperature: " + temp);

        boolean off = AC.onOrOff();
        System.out.println("The AC connected is: " + off);
    }
}
