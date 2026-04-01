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

        int i = 2;
        String name = architect.getDesignByIndex(i);
        System.out.println("the design at index " + i + " is " + name);

        String design = "Modern Design";
        int index = architect.getIndexByDesign(design);
        System.out.println("the index at " + design + " is " + index);

      
        boolean updated = architect.updateDesign("Modern Design", "Luxury Modern Design");
        System.out.println("Design updated: " + updated);

      
        boolean deleted = architect.deleteDesign("Rustic Design");
        System.out.println("Design deleted: " + deleted);

     
        System.out.println("Final Design List:");
        architect.getDesigns();
		
		Architect architect1 = new Architect();

        String designNames[] = {
            "Modern", "Minimalist", "Contemporary", "Industrial",
            "Traditional", "Scandinavian", "Bohemian", "Rustic",
            "ArtDeco", "Vintage", "Eclectic"
        };

        architect1.createInteriorDesignNames(designNames, 11);
        architect1.getInteriorDesignNames();
    }
}