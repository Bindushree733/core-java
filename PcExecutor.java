class PcExecutor{

	public static void main(String[] args){

	Pc pc1=new Pc();
	pc1.pcId=1;
	pc1.brand="Dell";
	pc1.processor="Intel i5";
	pc1.ram=16;
	pc1.storage=512;
	pc1.os="Windows 11";
	pc1.price=65000;
	pc1.type="Laptop";

	Hardware hardware1=new Hardware();
	hardware1.hardwareId=101;
	hardware1.motherboard="Dell MB";
	hardware1.gpu="Intel UHD";
	hardware1.powerSupply="65W";
	hardware1.cabinet="Slim";
	hardware1.coolingSystem="Fan";
	hardware1.keyboard="Dell Keyboard";
	hardware1.mouse="Dell Mouse";

	pc1.hardware=hardware1;


	Pc pc2=new Pc();
	pc2.pcId=2;
	pc2.brand="HP";
	pc2.processor="Intel i7";
	pc2.ram=16;
	pc2.storage=1024;
	pc2.os="Windows 11";
	pc2.price=85000;
	pc2.type="Laptop";

	Hardware hardware2=new Hardware();
	hardware2.hardwareId=102;
	hardware2.motherboard="HP MB";
	hardware2.gpu="Nvidia GTX";
	hardware2.powerSupply="90W";
	hardware2.cabinet="Slim";
	hardware2.coolingSystem="Fan";
	hardware2.keyboard="HP Keyboard";
	hardware2.mouse="HP Mouse";

	pc2.hardware=hardware2;


	Pc pc3=new Pc();
	pc3.pcId=3;
	pc3.brand="Lenovo";
	pc3.processor="Intel i5";
	pc3.ram=8;
	pc3.storage=512;
	pc3.os="Windows 10";
	pc3.price=55000;
	pc3.type="Desktop";

	Hardware hardware3=new Hardware();
	hardware3.hardwareId=103;
	hardware3.motherboard="Lenovo MB";
	hardware3.gpu="Intel HD";
	hardware3.powerSupply="450W";
	hardware3.cabinet="Tower";
	hardware3.coolingSystem="Fan";
	hardware3.keyboard="Lenovo Keyboard";
	hardware3.mouse="Lenovo Mouse";

	pc3.hardware=hardware3;
	
		Pc pc4=new Pc();
	pc4.pcId=4;
	pc4.brand="Apple";
	pc4.processor="M1";
	pc4.ram=16;
	pc4.storage=512;
	pc4.os="macOS";
	pc4.price=120000;
	pc4.type="Laptop";

	Hardware hardware4=new Hardware();
	hardware4.hardwareId=104;
	hardware4.motherboard="Apple MB";
	hardware4.gpu="Integrated";
	hardware4.powerSupply="70W";
	hardware4.cabinet="Aluminium";
	hardware4.coolingSystem="Fan";
	hardware4.keyboard="Magic Keyboard";
	hardware4.mouse="Magic Mouse";

	pc4.hardware=hardware4;


	Pc pc5=new Pc();
	pc5.pcId=5;
	pc5.brand="Asus";
	pc5.processor="Intel i7";
	pc5.ram=16;
	pc5.storage=1024;
	pc5.os="Windows 11";
	pc5.price=90000;
	pc5.type="Laptop";

	Hardware hardware5=new Hardware();
	hardware5.hardwareId=105;
	hardware5.motherboard="Asus MB";
	hardware5.gpu="RTX 3050";
	hardware5.powerSupply="120W";
	hardware5.cabinet="Gaming";
	hardware5.coolingSystem="Liquid";
	hardware5.keyboard="RGB Keyboard";
	hardware5.mouse="Gaming Mouse";

	pc5.hardware=hardware5;


	Pc pc6=new Pc();
	pc6.pcId=6;
	pc6.brand="Acer";
	pc6.processor="Intel i5";
	pc6.ram=8;
	pc6.storage=512;
	pc6.os="Windows 10";
	pc6.price=50000;
	pc6.type="Laptop";

	Hardware hardware6=new Hardware();
	hardware6.hardwareId=106;
	hardware6.motherboard="Acer MB";
	hardware6.gpu="Intel UHD";
	hardware6.powerSupply="65W";
	hardware6.cabinet="Slim";
	hardware6.coolingSystem="Fan";
	hardware6.keyboard="Acer Keyboard";
	hardware6.mouse="Acer Mouse";

	pc6.hardware=hardware6;


	Pc pc7=new Pc();
	pc7.pcId=7;
	pc7.brand="MSI";
	pc7.processor="Intel i9";
	pc7.ram=32;
	pc7.storage=1024;
	pc7.os="Windows 11";
	pc7.price=150000;
	pc7.type="Gaming";

	Hardware hardware7=new Hardware();
	hardware7.hardwareId=107;
	hardware7.motherboard="MSI MB";
	hardware7.gpu="RTX 4080";
	hardware7.powerSupply="750W";
	hardware7.cabinet="Gaming";
	hardware7.coolingSystem="Liquid";
	hardware7.keyboard="RGB Keyboard";
	hardware7.mouse="Gaming Mouse";

	pc7.hardware=hardware7;


	Pc pc8=new Pc();
	pc8.pcId=8;
	pc8.brand="Samsung";
	pc8.processor="Intel i5";
	pc8.ram=8;
	pc8.storage=256;
	pc8.os="Windows 10";
	pc8.price=48000;
	pc8.type="Laptop";

	Hardware hardware8=new Hardware();
	hardware8.hardwareId=108;
	hardware8.motherboard="Samsung MB";
	hardware8.gpu="Intel UHD";
	hardware8.powerSupply="60W";
	hardware8.cabinet="Slim";
	hardware8.coolingSystem="Fan";
	hardware8.keyboard="Samsung Keyboard";
	hardware8.mouse="Samsung Mouse";

	pc8.hardware=hardware8;


	Pc pc9=new Pc();
	pc9.pcId=9;
	pc9.brand="LG";
	pc9.processor="Intel i5";
	pc9.ram=8;
	pc9.storage=512;
	pc9.os="Windows 11";
	pc9.price=52000;
	pc9.type="Laptop";

	Hardware hardware9=new Hardware();
	hardware9.hardwareId=109;
	hardware9.motherboard="LG MB";
	hardware9.gpu="Intel UHD";
	hardware9.powerSupply="65W";
	hardware9.cabinet="Slim";
	hardware9.coolingSystem="Fan";
	hardware9.keyboard="LG Keyboard";
	hardware9.mouse="LG Mouse";

	pc9.hardware=hardware9;


	Pc pc10=new Pc();
	pc10.pcId=10;
	pc10.brand="Alienware";
	pc10.processor="Intel i9";
	pc10.ram=32;
	pc10.storage=2048;
	pc10.os="Windows 11";
	pc10.price=200000;
	pc10.type="Gaming";

	Hardware hardware10=new Hardware();
	hardware10.hardwareId=110;
	hardware10.motherboard="Alienware MB";
	hardware10.gpu="RTX 4090";
	hardware10.powerSupply="850W";
	hardware10.cabinet="Gaming";
	hardware10.coolingSystem="Liquid";
	hardware10.keyboard="RGB Keyboard";
	hardware10.mouse="Gaming Mouse";

	pc10.hardware=hardware10;


	Pc pc11=new Pc();
	pc11.pcId=11;
	pc11.brand="Dell";
	pc11.processor="Intel i3";
	pc11.ram=4;
	pc11.storage=256;
	pc11.os="Windows 10";
	pc11.price=30000;
	pc11.type="Desktop";

	Hardware hardware11=new Hardware();
	hardware11.hardwareId=111;
	hardware11.motherboard="Dell MB";
	hardware11.gpu="Integrated";
	hardware11.powerSupply="400W";
	hardware11.cabinet="Mini";
	hardware11.coolingSystem="Fan";
	hardware11.keyboard="Dell Keyboard";
	hardware11.mouse="Dell Mouse";

	pc11.hardware=hardware11;


	Pc pc12=new Pc();
	pc12.pcId=12;
	pc12.brand="HP";
	pc12.processor="Intel i5";
	pc12.ram=8;
	pc12.storage=512;
	pc12.os="Windows 11";
	pc12.price=55000;
	pc12.type="Desktop";

	Hardware hardware12=new Hardware();
	hardware12.hardwareId=112;
	hardware12.motherboard="HP MB";
	hardware12.gpu="Intel UHD";
	hardware12.powerSupply="450W";
	hardware12.cabinet="Tower";
	hardware12.coolingSystem="Fan";
	hardware12.keyboard="HP Keyboard";
	hardware12.mouse="HP Mouse";

	pc12.hardware=hardware12;


	Pc pc13=new Pc();
	pc13.pcId=13;
	pc13.brand="Lenovo";
	pc13.processor="Intel i7";
	pc13.ram=16;
	pc13.storage=1024;
	pc13.os="Windows 11";
	pc13.price=75000;
	pc13.type="Desktop";

	Hardware hardware13=new Hardware();
	hardware13.hardwareId=113;
	hardware13.motherboard="Lenovo MB";
	hardware13.gpu="GTX 1650";
	hardware13.powerSupply="500W";
	hardware13.cabinet="Tower";
	hardware13.coolingSystem="Fan";
	hardware13.keyboard="Lenovo Keyboard";
	hardware13.mouse="Lenovo Mouse";

	pc13.hardware=hardware13;


	Pc pc14=new Pc();
	pc14.pcId=14;
	pc14.brand="Apple";
	pc14.processor="M2";
	pc14.ram=16;
	pc14.storage=512;
	pc14.os="macOS";
	pc14.price=140000;
	pc14.type="Laptop";

	Hardware hardware14=new Hardware();
	hardware14.hardwareId=114;
	hardware14.motherboard="Apple MB";
	hardware14.gpu="Integrated";
	hardware14.powerSupply="70W";
	hardware14.cabinet="Aluminium";
	hardware14.coolingSystem="Fan";
	hardware14.keyboard="Magic Keyboard";
	hardware14.mouse="Magic Mouse";

	pc14.hardware=hardware14;


	Pc pc15=new Pc();
	pc15.pcId=15;
	pc15.brand="Asus";
	pc15.processor="Intel i5";
	pc15.ram=8;
	pc15.storage=512;
	pc15.os="Windows 11";
	pc15.price=60000;
	pc15.type="Laptop";

	Hardware hardware15=new Hardware();
	hardware15.hardwareId=115;
	hardware15.motherboard="Asus MB";
	hardware15.gpu="Intel UHD";
	hardware15.powerSupply="65W";
	hardware15.cabinet="Slim";
	hardware15.coolingSystem="Fan";
	hardware15.keyboard="Asus Keyboard";
	hardware15.mouse="Asus Mouse";

	pc15.hardware=hardware15;


	Pc pc16=new Pc();
	pc16.pcId=16;
	pc16.brand="Acer";
	pc16.processor="Intel i7";
	pc16.ram=16;
	pc16.storage=1024;
	pc16.os="Windows 11";
	pc16.price=80000;
	pc16.type="Laptop";

	Hardware hardware16=new Hardware();
	hardware16.hardwareId=116;
	hardware16.motherboard="Acer MB";
	hardware16.gpu="GTX 1650";
	hardware16.powerSupply="120W";
	hardware16.cabinet="Slim";
	hardware16.coolingSystem="Fan";
	hardware16.keyboard="Acer Keyboard";
	hardware16.mouse="Acer Mouse";

	pc16.hardware=hardware16;


	Pc pc17=new Pc();
	pc17.pcId=17;
	pc17.brand="MSI";
	pc17.processor="Intel i7";
	pc17.ram=16;
	pc17.storage=1024;
	pc17.os="Windows 11";
	pc17.price=110000;
	pc17.type="Gaming";

	Hardware hardware17=new Hardware();
	hardware17.hardwareId=117;
	hardware17.motherboard="MSI MB";
	hardware17.gpu="RTX 3060";
	hardware17.powerSupply="650W";
	hardware17.cabinet="Gaming";
	hardware17.coolingSystem="Liquid";
	hardware17.keyboard="RGB Keyboard";
	hardware17.mouse="Gaming Mouse";

	pc17.hardware=hardware17;


	Pc pc18=new Pc();
	pc18.pcId=18;
	pc18.brand="Samsung";
	pc18.processor="Intel i5";
	pc18.ram=8;
	pc18.storage=512;
	pc18.os="Windows 10";
	pc18.price=52000;
	pc18.type="Laptop";

	Hardware hardware18=new Hardware();
	hardware18.hardwareId=118;
	hardware18.motherboard="Samsung MB";
	hardware18.gpu="Intel UHD";
	hardware18.powerSupply="65W";
	hardware18.cabinet="Slim";
	hardware18.coolingSystem="Fan";
	hardware18.keyboard="Samsung Keyboard";
	hardware18.mouse="Samsung Mouse";

	pc18.hardware=hardware18;


	Pc pc19=new Pc();
	pc19.pcId=19;
	pc19.brand="LG";
	pc19.processor="Intel i5";
	pc19.ram=8;
	pc19.storage=512;
	pc19.os="Windows 11";
	pc19.price=54000;
	pc19.type="Laptop";

	Hardware hardware19=new Hardware();
	hardware19.hardwareId=119;
	hardware19.motherboard="LG MB";
	hardware19.gpu="Intel UHD";
	hardware19.powerSupply="65W";
	hardware19.cabinet="Slim";
	hardware19.coolingSystem="Fan";
	hardware19.keyboard="LG Keyboard";
	hardware19.mouse="LG Mouse";

	pc19.hardware=hardware19;


	Pc pc20=new Pc();
	pc20.pcId=20;
	pc20.brand="Alienware";
	pc20.processor="Intel i9";
	pc20.ram=32;
	pc20.storage=2048;
	pc20.os="Windows 11";
	pc20.price=210000;
	pc20.type="Gaming";

	Hardware hardware20=new Hardware();
	hardware20.hardwareId=120;
	hardware20.motherboard="Alienware MB";
	hardware20.gpu="RTX 4090";
	hardware20.powerSupply="850W";
	hardware20.cabinet="Gaming";
	hardware20.coolingSystem="Liquid";
	hardware20.keyboard="RGB Keyboard";
	hardware20.mouse="Gaming Mouse";

	pc20.hardware=hardware20;


	pc1.getHardwareDetails();
	pc2.getHardwareDetails();
	pc3.getHardwareDetails();
	pc4.getHardwareDetails();
	pc5.getHardwareDetails();
	pc6.getHardwareDetails();
	pc7.getHardwareDetails();
	pc8.getHardwareDetails();
	pc9.getHardwareDetails();
	pc10.getHardwareDetails();
	pc11.getHardwareDetails();
	pc12.getHardwareDetails();
	pc13.getHardwareDetails();
	pc14.getHardwareDetails();
	pc15.getHardwareDetails();
	pc16.getHardwareDetails();
	pc17.getHardwareDetails();
	pc18.getHardwareDetails();
	pc19.getHardwareDetails();
	pc20.getHardwareDetails();

	}
}