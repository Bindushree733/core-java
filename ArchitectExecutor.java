class ArchitectExecutor {
    public static void main(String[] args){

        Architect architect = new Architect();

        architect.addDesign("Modern Design");
        architect.addDesign("Contemporary Design");
        architect.addDesign("Minimalist Design");
        architect.addDesign("Industrial Design");
        architect.addDesign("Scandinavian Design");
        architect.addDesign("Traditional Design");
        architect.addDesign("Bohemian Design");
        architect.addDesign("Rustic Design");
        architect.addDesign("Art Deco Design");
        architect.addDesign("Mid-Century Modern");
        architect.addDesign("Transitional Design");

        System.out.println("Interior Design Styles:");
        architect.getDesigns();
    }
}