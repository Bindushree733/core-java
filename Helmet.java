class Helmet{

    int price;
    int weight;
    int size;
    int modelNo;
    int year;
    int stock;
    int code;
    int warranty;
    int length;
    int width;
    int height;
    int ventilation;

    Helmet(){
        System.out.println("Default Constructor Called");
    }

    Helmet(int price,int weight,int size,int modelNo,int year,int stock,
           int code,int warranty,int length,int width,int height,int ventilation){

        this.price=price;
        this.weight=weight;
        this.size=size;
        this.modelNo=modelNo;
        this.year=year;
        this.stock=stock;
        this.code=code;
        this.warranty=warranty;
        this.length=length;
        this.width=width;
        this.height=height;
        this.ventilation=ventilation;
    }
}