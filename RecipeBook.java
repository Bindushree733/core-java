class RecipeBook {

    public static void getSteps(String dish) {
        System.out.println("Fetching recipe steps for: " + dish);
        IngredientList.checkStock(dish);
        System.out.println("Recipe steps completed");
    }
}