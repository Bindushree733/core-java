class HappyDentRunner {
    public static void main(String[] args) {

        HappyDent h1 = new HappyDent();
        h1.flavor = "Mint";
        h1.brand = "HappyDent";
        h1.price = 10;
        h1.pieces = 12;
        h1.color = "White";
        h1.sugarFree = true;
        h1.ingredients = new String[]{"Xylitol","Mint","Flavor"};
        h1.availableStores = new String[]{"Store1","Store2"};

        HappyDent h2 = new HappyDent();
        h2.flavor = "Strawberry";
        h2.brand = "HappyDent";
        h2.price = 12;
        h2.pieces = 10;
        h2.color = "Pink";
        h2.sugarFree = true;
        h2.ingredients = new String[]{"Xylitol","Strawberry","Flavor"};
        h2.availableStores = new String[]{"ShopA","ShopB"};

        HappyDent h3 = new HappyDent();
        h3.flavor = "Orange";
        h3.brand = "HappyDent";
        h3.price = 15;
        h3.pieces = 14;
        h3.color = "Orange";
        h3.sugarFree = true;
        h3.ingredients = new String[]{"Xylitol","Orange","Flavor"};
        h3.availableStores = new String[]{"Mart1","Mart2"};

        HappyDent h4 = new HappyDent();
        h4.flavor = "Bubblegum";
        h4.brand = "HappyDent";
        h4.price = 11;
        h4.pieces = 11;
        h4.color = "LightPink";
        h4.sugarFree = true;
        h4.ingredients = new String[]{"Xylitol","Bubblegum","Flavor"};
        h4.availableStores = new String[]{"Outlet1","Outlet2"};

        System.out.println(h1.flavor+" "+h1.brand+" "+h1.price+" "+h1.pieces+" "+h1.color+" "+h1.sugarFree);
        for(String i : h1.ingredients) System.out.println(i);
        for(String s : h1.availableStores) System.out.println(s);

        System.out.println(h2.flavor+" "+h2.brand+" "+h2.price+" "+h2.pieces+" "+h2.color+" "+h2.sugarFree);
        for(String i : h2.ingredients) System.out.println(i);
        for(String s : h2.availableStores) System.out.println(s);

        System.out.println(h3.flavor+" "+h3.brand+" "+h3.price+" "+h3.pieces+" "+h3.color+" "+h3.sugarFree);
        for(String i : h3.ingredients) System.out.println(i);
        for(String s : h3.availableStores) System.out.println(s);

        System.out.println(h4.flavor+" "+h4.brand+" "+h4.price+" "+h4.pieces+" "+h4.color+" "+h4.sugarFree);
        for(String i : h4.ingredients) System.out.println(i);
        for(String s : h4.availableStores) System.out.println(s);
    }
}