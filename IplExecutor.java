class IplExecutor {

    public static void main(String[] args) {

        Ipl i1 = new Ipl(1, "RCB", "Chinnaswamy", 0, "Faf du Plessis", "Andy Flower", 9000000, 4,
                new Player(101, "Virat Kohli", "Batsman", "India", 18, 237, 7263, 130.2));

        Ipl i2 = new Ipl(2, "Mumbai Indians", "Wankhede", 5, "Hardik Pandya", "Mark Boucher", 9500000, 2,
                new Player(102, "Rohit Sharma", "Batsman", "India", 45, 243, 6211, 129.5));

        Ipl i3 = new Ipl(3, "CSK", "Chepauk", 5, "MS Dhoni", "Stephen Fleming", 9200000, 1,
                new Player(103, "MS Dhoni", "Wicket Keeper", "India", 7, 250, 5082, 135.4));

        Ipl i4 = new Ipl(4, "KKR", "Eden Gardens", 2, "Shreyas Iyer", "Chandrakant Pandit", 8000000, 3,
                new Player(104, "Andre Russell", "All Rounder", "West Indies", 12, 112, 2262, 174.0));

        Ipl i5 = new Ipl(5, "Delhi Capitals", "Arun Jaitley Stadium", 0, "Rishabh Pant", "Ricky Ponting", 7800000, 5,
                new Player(105, "Rishabh Pant", "Wicket Keeper", "India", 17, 98, 2838, 147.3));

        i1.getPlayerDetails();
        i2.getPlayerDetails();
        i3.getPlayerDetails();
        i4.getPlayerDetails();
        i5.getPlayerDetails();
    }
}