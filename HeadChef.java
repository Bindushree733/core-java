class HeadChef {

    public static void cook(String dish) {
        System.out.println("Head Chef started cooking: " + dish);
        RecipeBook.getSteps(dish);
        System.out.println("Head Chef completed cooking");
    }
}