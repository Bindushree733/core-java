class BreadRunner {
    public static void main(String[] args) {

        Bread b1 = new Bread();
        b1.type = "White Bread";
        b1.outletNames = new String[]{"Bakery1","Bakery2"};
        b1.ingredients = new String[]{"Flour","Yeast","Salt"};
        b1.shape = "Rectangle";

        Bread b2 = new Bread();
        b2.type = "Brown Bread";
        b2.outletNames = new String[]{"OutletA","OutletB"};
        b2.ingredients = new String[]{"Wheat","Yeast","Sugar"};
        b2.shape = "Square";

        Bread b3 = new Bread();
        b3.type = "Garlic Bread";
        b3.outletNames = new String[]{"Cafe1","Cafe2"};
        b3.ingredients = new String[]{"Flour","Garlic","Butter"};
        b3.shape = "Oval";

        Bread b4 = new Bread();
        b4.type = "Multigrain Bread";
        b4.outletNames = new String[]{"Store1","Store2"};
        b4.ingredients = new String[]{"Wheat","Oats","Seeds"};
        b4.shape = "Rectangle";

        System.out.println("Bread1: " + b1.type + " " + b1.shape);
        for(String o : b1.outletNames){
            System.out.println("Outlet: " + o);
        }
        for(String i : b1.ingredients){
            System.out.println("Ingredient: " + i);
        }

        System.out.println("Bread2: " + b2.type + " " + b2.shape);
        for(String o : b2.outletNames){
            System.out.println("Outlet: " + o);
        }
        for(String i : b2.ingredients){
            System.out.println("Ingredient: " + i);
        }

        System.out.println("Bread3: " + b3.type + " " + b3.shape);
        for(String o : b3.outletNames){
            System.out.println("Outlet: " + o);
        }
        for(String i : b3.ingredients){
            System.out.println("Ingredient: " + i);
        }

        System.out.println("Bread4: " + b4.type + " " + b4.shape);
        for(String o : b4.outletNames){
            System.out.println("Outlet: " + o);
        }
        for(String i : b4.ingredients){
            System.out.println("Ingredient: " + i);
        }
    }
}