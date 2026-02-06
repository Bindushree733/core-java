class WaterPurifier{
		static String brand="Kent";
		static String type="RO+UV";
		static int capacity=8;
		static boolean uv=true;
		static boolean ro=true;
		static String color="White";
		static int filterLife=6;
		static boolean mineralizer=true;
		static int warranty=1;
		static float price=15999F; 
		
	public static void main(String[] args){
		
		/*String brand="Kent";
		String type="RO+UV";
		int capacity=8;
		boolean uv=true;
		boolean ro=true;
		String color="White";
		int filterLife=6;
		boolean mineralizer=true;
		int warranty=1;
		float price=15999F;*/

		System.out.println("Brand: "+brand);
		System.out.println("Type: "+type);
		System.out.println("Capacity (L): "+capacity);
		System.out.println("UV: "+uv);
		System.out.println("RO: "+ro);
		System.out.println("Color: "+color);
		System.out.println("Filter Life (months): "+filterLife);
		System.out.println("Mineralizer: "+mineralizer);
		System.out.println("Warranty (yrs): "+warranty);
		System.out.println("Price: "+price);
	}
}
