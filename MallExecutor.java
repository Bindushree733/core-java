class MallExecutor{

	public static void main(String[] args){

	Mall mall1=new Mall();
	mall1.mallId=1;
	mall1.mallName="Orion Mall";
	mall1.mallLocation="Bangalore";
	mall1.floors=5;
	mall1.ownerName="Prestige";
	mall1.revenue=5000000;

	Shop shop1=new Shop();
	shop1.shopId=101;
	shop1.shopName="Nike";
	shop1.category="Sports";
	shop1.brand="Nike";
	shop1.employees=10;
	shop1.profit=100000;
	mall1.shop=shop1;


	Mall mall2=new Mall();
	mall2.mallId=2;
	mall2.mallName="Forum Mall";
	mall2.mallLocation="Bangalore";
	mall2.floors=4;
	mall2.ownerName="Forum Group";
	mall2.revenue=4200000;

	Shop shop2=new Shop();
	shop2.shopId=102;
	shop2.shopName="Adidas";
	shop2.category="Sports";
	shop2.brand="Adidas";
	shop2.employees=8;
	shop2.profit=90000;
	mall2.shop=shop2;


	Mall mall3=new Mall();
	mall3.mallId=3;
	mall3.mallName="Garuda Mall";
	mall3.mallLocation="Bangalore";
	mall3.floors=6;
	mall3.ownerName="Garuda Group";
	mall3.revenue=4500000;

	Shop shop3=new Shop();
	shop3.shopId=103;
	shop3.shopName="Puma";
	shop3.category="Sports";
	shop3.brand="Puma";
	shop3.employees=9;
	shop3.profit=85000;
	mall3.shop=shop3;


	Mall mall4=new Mall();
	mall4.mallId=4;
	mall4.mallName="UB City";
	mall4.mallLocation="Bangalore";
	mall4.floors=7;
	mall4.ownerName="UB Group";
	mall4.revenue=7000000;

	Shop shop4=new Shop();
	shop4.shopId=104;
	shop4.shopName="Zara";
	shop4.category="Fashion";
	shop4.brand="Zara";
	shop4.employees=12;
	shop4.profit=150000;
	mall4.shop=shop4;


	Mall mall5=new Mall();
	mall5.mallId=5;
	mall5.mallName="Phoenix Mall";
	mall5.mallLocation="Mumbai";
	mall5.floors=8;
	mall5.ownerName="Phoenix Group";
	mall5.revenue=8000000;

	Shop shop5=new Shop();
	shop5.shopId=105;
	shop5.shopName="H&M";
	shop5.category="Fashion";
	shop5.brand="H&M";
	shop5.employees=11;
	shop5.profit=140000;
	mall5.shop=shop5;


	Mall mall6=new Mall();
	mall6.mallId=6;
	mall6.mallName="Inorbit Mall";
	mall6.mallLocation="Hyderabad";
	mall6.floors=5;
	mall6.ownerName="Inorbit Group";
	mall6.revenue=4200000;

	Shop shop6=new Shop();
	shop6.shopId=106;
	shop6.shopName="Levis";
	shop6.category="Clothing";
	shop6.brand="Levis";
	shop6.employees=7;
	shop6.profit=70000;
	mall6.shop=shop6;


	Mall mall7=new Mall();
	mall7.mallId=7;
	mall7.mallName="Express Avenue";
	mall7.mallLocation="Chennai";
	mall7.floors=6;
	mall7.ownerName="EA Group";
	mall7.revenue=4600000;

	Shop shop7=new Shop();
	shop7.shopId=107;
	shop7.shopName="Apple Store";
	shop7.category="Electronics";
	shop7.brand="Apple";
	shop7.employees=15;
	shop7.profit=300000;
	mall7.shop=shop7;


	Mall mall8=new Mall();
	mall8.mallId=8;
	mall8.mallName="City Center";
	mall8.mallLocation="Kolkata";
	mall8.floors=4;
	mall8.ownerName="City Group";
	mall8.revenue=3800000;

	Shop shop8=new Shop();
	shop8.shopId=108;
	shop8.shopName="Samsung";
	shop8.category="Electronics";
	shop8.brand="Samsung";
	shop8.employees=9;
	shop8.profit=120000;
	mall8.shop=shop8;


	Mall mall9=new Mall();
	mall9.mallId=9;
	mall9.mallName="Central Mall";
	mall9.mallLocation="Pune";
	mall9.floors=5;
	mall9.ownerName="Central Group";
	mall9.revenue=4100000;

	Shop shop9=new Shop();
	shop9.shopId=109;
	shop9.shopName="Reliance Digital";
	shop9.category="Electronics";
	shop9.brand="Reliance";
	shop9.employees=10;
	shop9.profit=130000;
	mall9.shop=shop9;


	Mall mall10=new Mall();
	mall10.mallId=10;
	mall10.mallName="Lulu Mall";
	mall10.mallLocation="Kochi";
	mall10.floors=10;
	mall10.ownerName="Lulu Group";
	mall10.revenue=10000000;

	Shop shop10=new Shop();
	shop10.shopId=110;
	shop10.shopName="Lifestyle";
	shop10.category="Fashion";
	shop10.brand="Lifestyle";
	shop10.employees=20;
	shop10.profit=200000;
	mall10.shop=shop10;




	Mall mall11=new Mall();
	mall11.mallId=11;
	mall11.mallName="Gopalan Mall";
	mall11.mallLocation="Bangalore";
	mall11.floors=4;
	mall11.ownerName="Gopalan";
	mall11.revenue=3500000;

	Shop shop11=new Shop();
	shop11.shopId=111;
	shop11.shopName="Bata";
	shop11.category="Footwear";
	shop11.brand="Bata";
	shop11.employees=6;
	shop11.profit=60000;
	mall11.shop=shop11;


	Mall mall12=new Mall();
	mall12.mallId=12;
	mall12.mallName="Mantri Mall";
	mall12.mallLocation="Bangalore";
	mall12.floors=6;
	mall12.ownerName="Mantri";
	mall12.revenue=4200000;

	Shop shop12=new Shop();
	shop12.shopId=112;
	shop12.shopName="Woodland";
	shop12.category="Footwear";
	shop12.brand="Woodland";
	shop12.employees=7;
	shop12.profit=65000;
	mall12.shop=shop12;


	Mall mall13=new Mall();
	mall13.mallId=13;
	mall13.mallName="GT Mall";
	mall13.mallLocation="Bangalore";
	mall13.floors=5;
	mall13.ownerName="GT Group";
	mall13.revenue=3300000;

	Shop shop13=new Shop();
	shop13.shopId=113;
	shop13.shopName="Reebok";
	shop13.category="Sports";
	shop13.brand="Reebok";
	shop13.employees=8;
	shop13.profit=72000;
	mall13.shop=shop13;


	Mall mall14=new Mall();
	mall14.mallId=14;
	mall14.mallName="Sigma Mall";
	mall14.mallLocation="Bangalore";
	mall14.floors=3;
	mall14.ownerName="Sigma Group";
	mall14.revenue=2500000;

	Shop shop14=new Shop();
	shop14.shopId=114;
	shop14.shopName="Titan";
	shop14.category="Watches";
	shop14.brand="Titan";
	shop14.employees=5;
	shop14.profit=80000;
	mall14.shop=shop14;


	Mall mall15=new Mall();
	mall15.mallId=15;
	mall15.mallName="Brookfield Mall";
	mall15.mallLocation="Coimbatore";
	mall15.floors=6;
	mall15.ownerName="Brookfield";
	mall15.revenue=4700000;

	Shop shop15=new Shop();
	shop15.shopId=115;
	shop15.shopName="Fastrack";
	shop15.category="Watches";
	shop15.brand="Fastrack";
	shop15.employees=7;
	shop15.profit=75000;
	mall15.shop=shop15;


	Mall mall16=new Mall();
	mall16.mallId=16;
	mall16.mallName="VR Mall";
	mall16.mallLocation="Chennai";
	mall16.floors=8;
	mall16.ownerName="VR Group";
	mall16.revenue=6200000;

	Shop shop16=new Shop();
	shop16.shopId=116;
	shop16.shopName="Sony";
	shop16.category="Electronics";
	shop16.brand="Sony";
	shop16.employees=12;
	shop16.profit=200000;
	mall16.shop=shop16;


	Mall mall17=new Mall();
	mall17.mallId=17;
	mall17.mallName="DLF Mall";
	mall17.mallLocation="Delhi";
	mall17.floors=9;
	mall17.ownerName="DLF";
	mall17.revenue=9000000;

	Shop shop17=new Shop();
	shop17.shopId=117;
	shop17.shopName="Rolex";
	shop17.category="Luxury";
	shop17.brand="Rolex";
	shop17.employees=5;
	shop17.profit=500000;
	mall17.shop=shop17;


	Mall mall18=new Mall();
	mall18.mallId=18;
	mall18.mallName="Select City Walk";
	mall18.mallLocation="Delhi";
	mall18.floors=7;
	mall18.ownerName="Select Group";
	mall18.revenue=7500000;

	Shop shop18=new Shop();
	shop18.shopId=118;
	shop18.shopName="Gucci";
	shop18.category="Luxury";
	shop18.brand="Gucci";
	shop18.employees=6;
	shop18.profit=450000;
	mall18.shop=shop18;


	Mall mall19=new Mall();
	mall19.mallId=19;
	mall19.mallName="Quest Mall";
	mall19.mallLocation="Kolkata";
	mall19.floors=6;
	mall19.ownerName="Quest Group";
	mall19.revenue=5200000;

	Shop shop19=new Shop();
	shop19.shopId=119;
	shop19.shopName="Louis Vuitton";
	shop19.category="Luxury";
	shop19.brand="LV";
	shop19.employees=6;
	shop19.profit=480000;
	mall19.shop=shop19;


	Mall mall20=new Mall();
	mall20.mallId=20;
	mall20.mallName="South City Mall";
	mall20.mallLocation="Kolkata";
	mall20.floors=5;
	mall20.ownerName="South City Group";
	mall20.revenue=4300000;

	Shop shop20=new Shop();
	shop20.shopId=120;
	shop20.shopName="Pantaloons";
	shop20.category="Fashion";
	shop20.brand="Pantaloons";
	shop20.employees=10;
	shop20.profit=95000;
	mall20.shop=shop20;


	mall1.getShopDetails();
	mall2.getShopDetails();
	mall3.getShopDetails();
	mall4.getShopDetails();
	mall5.getShopDetails();
	mall6.getShopDetails();
	mall7.getShopDetails();
	mall8.getShopDetails();
	mall9.getShopDetails();
	mall10.getShopDetails();
	mall11.getShopDetails();
	mall12.getShopDetails();
	mall13.getShopDetails();
	mall14.getShopDetails();
	mall15.getShopDetails();
	mall16.getShopDetails();
	mall17.getShopDetails();
	mall18.getShopDetails();
	mall19.getShopDetails();
	mall20.getShopDetails();

	}
}