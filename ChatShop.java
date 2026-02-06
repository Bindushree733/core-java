class ChatShop{
	public static void main(String[] ChatShop){

		String chatItems[]={"Sweet Corn Chat","Fruit Chat","Chana Chat","Paneer Chat",
		"Moong Dal Chat","Sprouts Chat","Mushroom Pakoda","Veg Cutlet","Bread Pakoda","Cheese Balls"};
		
		String teaItems[]={
		"Assam Tea","Darjeeling Tea","Kashmiri Kahwa","Saffron Tea",
		"Mint Tea","Rose Tea","Chocolate Tea","Vanilla Tea",
		"Caramel Tea","Jaggery Tea"};
		
		for(String tea:teaItems){
			System.out.println(tea);
		}
	
		
		String sweetCornChat= chatItems[0];
		String fruitChat=chatItems[1];
		String assamTea=teaItems[0];
		String jaggeryTea=teaItems[9];
		
		int size=chatItems.length;
		System.out.println("the length of chat items are"+size);
		System.out.println(sweetCornChat+" "+fruitChat);
		System.out.println(assamTea+" "+jaggeryTea);
		System.out.println("the list of chatItems available are");
		for(String chatItem:chatItems){
			System.out.println(chatItem);
		
	}}
}
