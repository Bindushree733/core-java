class Bag{

    int capacity;
    int weight;
    int price;
    int zipCount;
    int pocketCount;
    int height;
    int width;
    int length;
    int warranty;
    int modelNo;
    int stock;
    int code;

    Bag(){
        System.out.println("Default Constructor Called");
    }

    Bag(int capacity,int weight,int price,int zipCount,int pocketCount,int height,
        int width,int length,int warranty,int modelNo,int stock,int code){

        this.capacity=capacity;
        this.weight=weight;
        this.price=price;
        this.zipCount=zipCount;
        this.pocketCount=pocketCount;
        this.height=height;
        this.width=width;
        this.length=length;
        this.warranty=warranty;
        this.modelNo=modelNo;
        this.stock=stock;
        this.code=code;
    }
}

