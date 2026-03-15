class Book{

    int pages;
    int price;
    int weight;
    int edition;
    int year;
    int volume;
    int copies;
    int shelfNo;
    int rackNo;
    int code;
    int rating;
    int stock;

    Book(){
        System.out.println("Default Constructor Called");
    }

    Book(int pages,int price,int weight,int edition,int year,int volume,
         int copies,int shelfNo,int rackNo,int code,int rating,int stock){

        this.pages=pages;
        this.price=price;
        this.weight=weight;
        this.edition=edition;
        this.year=year;
        this.volume=volume;
        this.copies=copies;
        this.shelfNo=shelfNo;
        this.rackNo=rackNo;
        this.code=code;
        this.rating=rating;
        this.stock=stock;
    }
}

