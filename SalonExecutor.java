class SalonExecutor{

	public static void main(String[] args){

	Salon s1=new Salon();
	s1.salonId=1;
	s1.salonName="Style Studio";
	s1.location="Bangalore";
	s1.ownerName="Ramesh";
	s1.establishedYear=2010;
	s1.totalStaff=8;
	s1.openingTime="9 AM";
	s1.rating=5;

	Service sv1=new Service();
	sv1.serviceId=101;
	sv1.serviceName="Hair Cut";
	sv1.category="Hair";
	sv1.price=300;
	sv1.durationMinutes=30;
	sv1.stylistName="Arjun";
	sv1.appointmentRequired=false;
	sv1.description="Basic Hair Cutting";

	s1.service=sv1;


	Salon s2=new Salon();
	s2.salonId=2;
	s2.salonName="Glow Salon";
	s2.location="Mysore";
	s2.ownerName="Mahesh";
	s2.establishedYear=2012;
	s2.totalStaff=6;
	s2.openingTime="10 AM";
	s2.rating=4;

	Service sv2=new Service();
	sv2.serviceId=102;
	sv2.serviceName="Facial";
	sv2.category="Skin";
	sv2.price=800;
	sv2.durationMinutes=60;
	sv2.stylistName="Priya";
	sv2.appointmentRequired=true;
	sv2.description="Skin Glow Facial";

	s2.service=sv2;


	Salon s3=new Salon();
	s3.salonId=3;
	s3.salonName="Urban Style";
	s3.location="Hyderabad";
	s3.ownerName="Karthik";
	s3.establishedYear=2015;
	s3.totalStaff=10;
	s3.openingTime="9 AM";
	s3.rating=5;

	Service sv3=new Service();
	sv3.serviceId=103;
	sv3.serviceName="Hair Coloring";
	sv3.category="Hair";
	sv3.price=1200;
	sv3.durationMinutes=90;
	sv3.stylistName="Sanjay";
	sv3.appointmentRequired=true;
	sv3.description="Premium Hair Coloring";

	s3.service=sv3;


	Salon s4=new Salon();
	s4.salonId=4;
	s4.salonName="Beauty Hub";
	s4.location="Chennai";
	s4.ownerName="Anita";
	s4.establishedYear=2013;
	s4.totalStaff=7;
	s4.openingTime="10 AM";
	s4.rating=4;

	Service sv4=new Service();
	sv4.serviceId=104;
	sv4.serviceName="Manicure";
	sv4.category="Nails";
	sv4.price=500;
	sv4.durationMinutes=40;
	sv4.stylistName="Divya";
	sv4.appointmentRequired=false;
	sv4.description="Hand Nail Care";

	s4.service=sv4;


	Salon s5=new Salon();
	s5.salonId=5;
	s5.salonName="Luxury Salon";
	s5.location="Mumbai";
	s5.ownerName="Amit";
	s5.establishedYear=2018;
	s5.totalStaff=12;
	s5.openingTime="9 AM";
	s5.rating=5;

	Service sv5=new Service();
	sv5.serviceId=105;
	sv5.serviceName="Pedicure";
	sv5.category="Nails";
	sv5.price=600;
	sv5.durationMinutes=45;
	sv5.stylistName="Riya";
	sv5.appointmentRequired=false;
	sv5.description="Foot Nail Care";

	s5.service=sv5;
	
		Salon s6=new Salon();
	s6.salonId=6;
	s6.salonName="Smart Style";
	s6.location="Pune";
	s6.ownerName="Rahul";
	s6.establishedYear=2014;
	s6.totalStaff=7;
	s6.openingTime="9 AM";
	s6.rating=4;

	Service sv6=new Service();
	sv6.serviceId=106;
	sv6.serviceName="Hair Spa";
	sv6.category="Hair";
	sv6.price=900;
	sv6.durationMinutes=60;
	sv6.stylistName="Vikram";
	sv6.appointmentRequired=true;
	sv6.description="Hair Nourishment";
	s6.service=sv6;


	Salon s7=new Salon();
	s7.salonId=7;
	s7.salonName="Royal Beauty";
	s7.location="Delhi";
	s7.ownerName="Suresh";
	s7.establishedYear=2011;
	s7.totalStaff=9;
	s7.openingTime="10 AM";
	s7.rating=5;

	Service sv7=new Service();
	sv7.serviceId=107;
	sv7.serviceName="Beard Trim";
	sv7.category="Grooming";
	sv7.price=200;
	sv7.durationMinutes=20;
	sv7.stylistName="Arun";
	sv7.appointmentRequired=false;
	sv7.description="Beard Styling";
	s7.service=sv7;


	Salon s8=new Salon();
	s8.salonId=8;
	s8.salonName="Glamour Salon";
	s8.location="Kolkata";
	s8.ownerName="Meena";
	s8.establishedYear=2016;
	s8.totalStaff=8;
	s8.openingTime="9 AM";
	s8.rating=4;

	Service sv8=new Service();
	sv8.serviceId=108;
	sv8.serviceName="Hair Straightening";
	sv8.category="Hair";
	sv8.price=2500;
	sv8.durationMinutes=120;
	sv8.stylistName="Neha";
	sv8.appointmentRequired=true;
	sv8.description="Permanent Hair Straightening";
	s8.service=sv8;


	Salon s9=new Salon();
	s9.salonId=9;
	s9.salonName="Beauty Palace";
	s9.location="Jaipur";
	s9.ownerName="Kiran";
	s9.establishedYear=2013;
	s9.totalStaff=6;
	s9.openingTime="10 AM";
	s9.rating=4;

	Service sv9=new Service();
	sv9.serviceId=109;
	sv9.serviceName="Waxing";
	sv9.category="Skin";
	sv9.price=400;
	sv9.durationMinutes=35;
	sv9.stylistName="Ritu";
	sv9.appointmentRequired=false;
	sv9.description="Body Hair Removal";
	s9.service=sv9;


	Salon s10=new Salon();
	s10.salonId=10;
	s10.salonName="Urban Look";
	s10.location="Ahmedabad";
	s10.ownerName="Deepak";
	s10.establishedYear=2017;
	s10.totalStaff=7;
	s10.openingTime="9 AM";
	s10.rating=4;

	Service sv10=new Service();
	sv10.serviceId=110;
	sv10.serviceName="Hair Wash";
	sv10.category="Hair";
	sv10.price=150;
	sv10.durationMinutes=15;
	sv10.stylistName="Ramesh";
	sv10.appointmentRequired=false;
	sv10.description="Hair Cleaning";
	s10.service=sv10;


	Salon s11=new Salon();
	s11.salonId=11;
	s11.salonName="Golden Touch";
	s11.location="Nagpur";
	s11.ownerName="Vinay";
	s11.establishedYear=2012;
	s11.totalStaff=5;
	s11.openingTime="9 AM";
	s11.rating=4;

	Service sv11=new Service();
	sv11.serviceId=111;
	sv11.serviceName="Threading";
	sv11.category="Face";
	sv11.price=120;
	sv11.durationMinutes=10;
	sv11.stylistName="Anjali";
	sv11.appointmentRequired=false;
	sv11.description="Eyebrow Threading";
	s11.service=sv11;


	Salon s12=new Salon();
	s12.salonId=12;
	s12.salonName="Glow Studio";
	s12.location="Lucknow";
	s12.ownerName="Amit";
	s12.establishedYear=2015;
	s12.totalStaff=6;
	s12.openingTime="10 AM";
	s12.rating=4;

	Service sv12=new Service();
	sv12.serviceId=112;
	sv12.serviceName="Hair Rebonding";
	sv12.category="Hair";
	sv12.price=3000;
	sv12.durationMinutes=150;
	sv12.stylistName="Sneha";
	sv12.appointmentRequired=true;
	sv12.description="Hair Smoothening";
	s12.service=sv12;


	Salon s13=new Salon();
	s13.salonId=13;
	s13.salonName="Elegant Salon";
	s13.location="Trivandrum";
	s13.ownerName="Joseph";
	s13.establishedYear=2014;
	s13.totalStaff=7;
	s13.openingTime="9 AM";
	s13.rating=5;

	Service sv13=new Service();
	sv13.serviceId=113;
	sv13.serviceName="Makeup";
	sv13.category="Beauty";
	sv13.price=2000;
	sv13.durationMinutes=90;
	sv13.stylistName="Maria";
	sv13.appointmentRequired=true;
	sv13.description="Party Makeup";
	s13.service=sv13;


	Salon s14=new Salon();
	s14.salonId=14;
	s14.salonName="Beauty Corner";
	s14.location="Patna";
	s14.ownerName="Sanjay";
	s14.establishedYear=2013;
	s14.totalStaff=5;
	s14.openingTime="10 AM";
	s14.rating=4;

	Service sv14=new Service();
	sv14.serviceId=114;
	sv14.serviceName="Hair Styling";
	sv14.category="Hair";
	sv14.price=350;
	sv14.durationMinutes=30;
	sv14.stylistName="Rohit";
	sv14.appointmentRequired=false;
	sv14.description="Modern Hair Style";
	s14.service=sv14;


	Salon s15=new Salon();
	s15.salonId=15;
	s15.salonName="Style King";
	s15.location="Mangalore";
	s15.ownerName="Prakash";
	s15.establishedYear=2016;
	s15.totalStaff=6;
	s15.openingTime="9 AM";
	s15.rating=4;

	Service sv15=new Service();
	sv15.serviceId=115;
	sv15.serviceName="Hair Massage";
	sv15.category="Hair";
	sv15.price=250;
	sv15.durationMinutes=20;
	sv15.stylistName="Sathish";
	sv15.appointmentRequired=false;
	sv15.description="Relaxing Head Massage";
	s15.service=sv15;
	
		Salon s16=new Salon();
	s16.salonId=16;
	s16.salonName="Trendy Salon";
	s16.location="Coimbatore";
	s16.ownerName="Hari";
	s16.establishedYear=2017;
	s16.totalStaff=6;
	s16.openingTime="9 AM";
	s16.rating=4;

	Service sv16=new Service();
	sv16.serviceId=116;
	sv16.serviceName="Hair Smoothening";
	sv16.category="Hair";
	sv16.price=2800;
	sv16.durationMinutes=120;
	sv16.stylistName="Vijay";
	sv16.appointmentRequired=true;
	sv16.description="Smooth Hair Treatment";
	s16.service=sv16;


	Salon s17=new Salon();
	s17.salonId=17;
	s17.salonName="Glamour Touch";
	s17.location="Indore";
	s17.ownerName="Nikhil";
	s17.establishedYear=2014;
	s17.totalStaff=7;
	s17.openingTime="10 AM";
	s17.rating=4;

	Service sv17=new Service();
	sv17.serviceId=117;
	sv17.serviceName="Bridal Makeup";
	sv17.category="Beauty";
	sv17.price=5000;
	sv17.durationMinutes=150;
	sv17.stylistName="Pooja";
	sv17.appointmentRequired=true;
	sv17.description="Wedding Makeup";
	s17.service=sv17;


	Salon s18=new Salon();
	s18.salonId=18;
	s18.salonName="Urban Glam";
	s18.location="Chandigarh";
	s18.ownerName="Manish";
	s18.establishedYear=2016;
	s18.totalStaff=8;
	s18.openingTime="9 AM";
	s18.rating=5;

	Service sv18=new Service();
	sv18.serviceId=118;
	sv18.serviceName="Hair Highlights";
	sv18.category="Hair";
	sv18.price=2200;
	sv18.durationMinutes=90;
	sv18.stylistName="Ritika";
	sv18.appointmentRequired=true;
	sv18.description="Hair Color Highlights";
	s18.service=sv18;


	Salon s19=new Salon();
	s19.salonId=19;
	s19.salonName="Beauty Zone";
	s19.location="Guwahati";
	s19.ownerName="Anup";
	s19.establishedYear=2015;
	s19.totalStaff=5;
	s19.openingTime="10 AM";
	s19.rating=4;

	Service sv19=new Service();
	sv19.serviceId=119;
	sv19.serviceName="Face Cleanup";
	sv19.category="Skin";
	sv19.price=400;
	sv19.durationMinutes=30;
	sv19.stylistName="Rekha";
	sv19.appointmentRequired=false;
	sv19.description="Skin Cleaning Treatment";
	s19.service=sv19;


	Salon s20=new Salon();
	s20.salonId=20;
	s20.salonName="Royal Look";
	s20.location="Shillong";
	s20.ownerName="David";
	s20.establishedYear=2018;
	s20.totalStaff=6;
	s20.openingTime="9 AM";
	s20.rating=5;

	Service sv20=new Service();
	sv20.serviceId=120;
	sv20.serviceName="Hair Keratin";
	sv20.category="Hair";
	sv20.price=3500;
	sv20.durationMinutes=150;
	sv20.stylistName="John";
	sv20.appointmentRequired=true;
	sv20.description="Keratin Hair Treatment";
	s20.service=sv20;
	
	s1.getServiceDetails();
s2.getServiceDetails();
s3.getServiceDetails();
s4.getServiceDetails();
s5.getServiceDetails();
s6.getServiceDetails();
s7.getServiceDetails();
s8.getServiceDetails();
s9.getServiceDetails();
s10.getServiceDetails();
s11.getServiceDetails();
s12.getServiceDetails();
s13.getServiceDetails();
s14.getServiceDetails();
s15.getServiceDetails();
s16.getServiceDetails();
s17.getServiceDetails();
s18.getServiceDetails();
s19.getServiceDetails();
s20.getServiceDetails();
	}
}
