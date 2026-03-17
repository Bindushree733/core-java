class DanceExecutor {

    public static void main(String[] args) {

        Dance d1 = new Dance(1, "Bharatanatyam", "India", "Classical", "Traditional", "Carnatic",
                5, 60.0,
                new Form(101, "Basic", "Medium", "Offline", "Rukmini Devi", "Classical", 5, 4.8));

        Dance d2 = new Dance(2, "Kathak", "India", "Classical", "Traditional", "Hindustani",
                4, 55.0,
                new Form(102, "Advanced", "Hard", "Offline", "Birju Maharaj", "Classical", 10, 4.9));

        Dance d3 = new Dance(3, "Hip Hop", "USA", "Modern", "Casual", "Western",
                6, 45.0,
                new Form(103, "Intermediate", "Medium", "Online", "Chris Brown", "Street", 3, 4.5));

        Dance d4 = new Dance(4, "Ballet", "France", "Classical", "Elegant", "Instrumental",
                3, 70.0,
                new Form(104, "Advanced", "Hard", "Offline", "Anna Pavlova", "Classical", 12, 4.7));

        Dance d5 = new Dance(5, "Salsa", "Cuba", "Latin", "Colorful", "Latin",
                2, 50.0,
                new Form(105, "Beginner", "Easy", "Online", "Carlos", "Social", 2, 4.3));

        d1.getFormDetails();
        d2.getFormDetails();
        d3.getFormDetails();
        d4.getFormDetails();
        d5.getFormDetails();
    }
}