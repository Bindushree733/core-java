class Fan{

    int blades;
    int speed;
    int power;
    int price;
    int weight;
    int warranty;
    int modelNo;
    int year;
    int stock;
    int code;
    int voltage;
    int rpm;

    Fan(){
        System.out.println("Default Constructor Called");
    }

    Fan(int blades,int speed,int power,int price,int weight,int warranty,
        int modelNo,int year,int stock,int code,int voltage,int rpm){

        this.blades=blades;
        this.speed=speed;
        this.power=power;
        this.price=price;
        this.weight=weight;
        this.warranty=warranty;
        this.modelNo=modelNo;
        this.year=year;
        this.stock=stock;
        this.code=code;
        this.voltage=voltage;
        this.rpm=rpm;
    }
}

