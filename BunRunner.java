class BunRunner {
    public static void main(String[] args) {

        Bun b1 = new Bun();
        b1.name = "Sweet Bun";
        b1.price = 25;
        b1.flavor = "Vanilla";
        b1.size = "Medium";
        b1.color = "Brown";
        b1.weight = 0.2;
        b1.fresh = true;
        b1.brand = "BakeHouse";
        b1.calories = 200;
        b1.shape = "Round";
        b1.ingredients = new String[]{"Flour","Sugar","Butter"};
        b1.stores = new String[]{"Store1","Store2"};

        Bun b2 = new Bun();
        b2.name = "Chocolate Bun";
        b2.price = 30;
        b2.flavor = "Chocolate";
        b2.size = "Medium";
        b2.color = "DarkBrown";
        b2.weight = 0.25;
        b2.fresh = true;
        b2.brand = "BakeLand";
        b2.calories = 250;
        b2.shape = "Round";
        b2.ingredients = new String[]{"Flour","Cocoa","Sugar"};
        b2.stores = new String[]{"StoreA","StoreB"};

        Bun b3 = new Bun();
        b3.name = "Butter Bun";
        b3.price = 20;
        b3.flavor = "Butter";
        b3.size = "Small";
        b3.color = "LightBrown";
        b3.weight = 0.18;
        b3.fresh = true;
        b3.brand = "FreshBake";
        b3.calories = 180;
        b3.shape = "Oval";
        b3.ingredients = new String[]{"Flour","Butter","Salt"};
        b3.stores = new String[]{"Bakery1","Bakery2"};

        Bun b4 = new Bun();
        b4.name = "Fruit Bun";
        b4.price = 35;
        b4.flavor = "Fruit";
        b4.size = "Large";
        b4.color = "Golden";
        b4.weight = 0.3;
        b4.fresh = true;
        b4.brand = "SuperBake";
        b4.calories = 270;
        b4.shape = "Round";
        b4.ingredients = new String[]{"Flour","DryFruits","Sugar"};
        b4.stores = new String[]{"Outlet1","Outlet2"};

        System.out.println(b1.name+" "+b1.price+" "+b1.flavor+" "+b1.size+" "+b1.color+" "+b1.weight+" "+b1.fresh+" "+b1.brand+" "+b1.calories+" "+b1.shape);
        for(String i : b1.ingredients){ System.out.println(i); }
        for(String s : b1.stores){ System.out.println(s); }

        System.out.println(b2.name+" "+b2.price+" "+b2.flavor+" "+b2.size+" "+b2.color+" "+b2.weight+" "+b2.fresh+" "+b2.brand+" "+b2.calories+" "+b2.shape);
        for(String i : b2.ingredients){ System.out.println(i); }
        for(String s : b2.stores){ System.out.println(s); }

        System.out.println(b3.name+" "+b3.price+" "+b3.flavor+" "+b3.size+" "+b3.color+" "+b3.weight+" "+b3.fresh+" "+b3.brand+" "+b3.calories+" "+b3.shape);
        for(String i : b3.ingredients){ System.out.println(i); }
        for(String s : b3.stores){ System.out.println(s); }

        System.out.println(b4.name+" "+b4.price+" "+b4.flavor+" "+b4.size+" "+b4.color+" "+b4.weight+" "+b4.fresh+" "+b4.brand+" "+b4.calories+" "+b4.shape);
        for(String i : b4.ingredients){ System.out.println(i); }
        for(String s : b4.stores){ System.out.println(s); }
    }
}