class NutritionTable {

    private int productId;
    private String productName;
    private double calories;
    private double protein;
    private double fat;
    private double carbohydrates;
    private String servingSize;

    
    public void setProductId(int productId){
	this.productId = productId;
	}
    public void setProductName(String productName){
	this.productName = productName; 
	}
    public void setCalories(double calories){
	this.calories = calories; 
	}
    public void setProtein(double protein){
	this.protein = protein;
	}
    public void setFat(double fat){
	this.fat = fat;
	}
    public void setCarbohydrates(double carbohydrates){
	this.carbohydrates = carbohydrates; 
	}
    public void setServingSize(String servingSize){
	this.servingSize = servingSize; 
	}

  
    public int getProductId(){
	return productId; 
	}
    public String getProductName(){
	return productName; 
	}
    public double getCalories(){
	return calories; 
	}
    public double getProtein(){
	return protein; 
	}
    public double getFat(){
	return fat; 
	}
    public double getCarbohydrates(){
	return carbohydrates; 
	}
    public String getServingSize(){
	return servingSize; 
	}
}