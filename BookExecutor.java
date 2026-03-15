class BookExecutor{
    public static void main(String[] args){

        Book ref=new Book(300,500,1,3,2023,2,50,5,10,101,4,20);

        System.out.println(ref.pages);
        System.out.println(ref.price);
        System.out.println(ref.weight);
        System.out.println(ref.edition);
        System.out.println(ref.year);
        System.out.println(ref.volume);
        System.out.println(ref.copies);
        System.out.println(ref.shelfNo);
        System.out.println(ref.rackNo);
        System.out.println(ref.code);
        System.out.println(ref.rating);
        System.out.println(ref.stock);
    }
}