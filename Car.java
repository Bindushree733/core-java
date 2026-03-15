class Car{

int price,weight,speed,modelNo,year,stock,code,warranty,doors,seats,fuelCapacity,mileage;

Car(){
System.out.println("Default Constructor Called");
}

Car(int price,int weight,int speed,int modelNo,int year,int stock,int code,int warranty,int doors,int seats,int fuelCapacity,int mileage){

this.price=price;
this.weight=weight;
this.speed=speed;
this.modelNo=modelNo;
this.year=year;
this.stock=stock;
this.code=code;
this.warranty=warranty;
this.doors=doors;
this.seats=seats;
this.fuelCapacity=fuelCapacity;
this.mileage=mileage;
}
}

