class Chair{

    int height;
    int width;
    int weight;
    int price;
    int legs;
    int warranty;
    int modelNo;
    int year;
    int stock;
    int code;
    int capacity;
    int cushionSize;

    Chair(){
        System.out.println("Default Constructor Called");
    }

    Chair(int height,int width,int weight,int price,int legs,int warranty,
          int modelNo,int year,int stock,int code,int capacity,int cushionSize){

        this.height=height;
        this.width=width;
        this.weight=weight;
        this.price=price;
        this.legs=legs;
        this.warranty=warranty;
        this.modelNo=modelNo;
        this.year=year;
        this.stock=stock;
        this.code=code;
        this.capacity=capacity;
        this.cushionSize=cushionSize;
    }
}

