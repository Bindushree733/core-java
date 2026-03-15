class Monitor{

    int price;
    int weight;
    int size;
    int resolution;
    int modelNo;
    int year;
    int stock;
    int code;
    int warranty;
    int refreshRate;
    int width;
    int height;

    Monitor(){
        System.out.println("Default Constructor Called");
    }

    Monitor(int price,int weight,int size,int resolution,int modelNo,int year,
            int stock,int code,int warranty,int refreshRate,int width,int height){

        this.price=price;
        this.weight=weight;
        this.size=size;
        this.resolution=resolution;
        this.modelNo=modelNo;
        this.year=year;
        this.stock=stock;
        this.code=code;
        this.warranty=warranty;
        this.refreshRate=refreshRate;
        this.width=width;
        this.height=height;
    }
}