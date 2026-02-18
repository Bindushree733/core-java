class SwiggyExecutor{
	public static void main(String[] args){
		String foodName="Paneer Tikka Roll";
		double price=Swiggy.search(foodName);
	System.out.println("the food name is "+foodName+" and price is"+price);
	}
}
