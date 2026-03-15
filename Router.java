class Router{

    int price;
    int weight;
    int antennas;
    int ports;
    int speed;
    int modelNo;
    int year;
    int stock;
    int code;
    int warranty;
    int range;
    int devices;

    Router(){
        System.out.println("Default Constructor Called");
    }

    Router(int price,int weight,int antennas,int ports,int speed,int modelNo,
           int year,int stock,int code,int warranty,int range,int devices){

        this.price=price;
        this.weight=weight;
        this.antennas=antennas;
        this.ports=ports;
        this.speed=speed;
        this.modelNo=modelNo;
        this.year=year;
        this.stock=stock;
        this.code=code;
        this.warranty=warranty;
        this.range=range;
        this.devices=devices;
    }
}