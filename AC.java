class AC{

    int ton;
    int power;
    int price;
    int weight;
    int warranty;
    int modelNo;
    int year;
    int stock;
    int code;
    int voltage;
    int capacity;
    int temperature;

    AC(){
        System.out.println("Default Constructor Called");
    }

    AC(int ton,int power,int price,int weight,int warranty,int modelNo,
       int year,int stock,int code,int voltage,int capacity,int temperature){

        this.ton=ton;
        this.power=power;
        this.price=price;
        this.weight=weight;
        this.warranty=warranty;
        this.modelNo=modelNo;
        this.year=year;
        this.stock=stock;
        this.code=code;
        this.voltage=voltage;
        this.capacity=capacity;
        this.temperature=temperature;
    }
}

