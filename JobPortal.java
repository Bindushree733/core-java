class JobPortal {

    public static String[] searchJobsByCompany(String companyName) {

        System.out.println("Invoked searchJobsByCompany");

        if (companyName == "Google") {
            String googleJobs[] = {
                "Software Engineer","Site Reliability Engineer",
                "AI Research Scientist","Cloud Architect",
                "Android Developer","Product Manager",
                "UX Designer","Data Scientist"
            };
            return googleJobs;
        }

        else if (companyName == "Microsoft") {
            String microsoftJobs[] = {
                "Azure Engineer","DotNet Developer",
                "Security Analyst","Cloud Consultant",
                "Game Developer","Program Manager",
                "Power BI Developer","Support Engineer"
            };
            return microsoftJobs;
        }

        else if (companyName == "Amazon") {
            String amazonJobs[] = {
                "AWS Engineer","Backend Developer",
                "Data Engineer","DevOps Engineer",
                "Operations Manager","QA Engineer",
                "Robotics Engineer","Technical Account Manager"
            };
            return amazonJobs;
        }

        else if (companyName == "Apple") {
            String appleJobs[] = {
                "iOS Developer","Hardware Engineer",
                "Embedded Systems Engineer",
                "Product Designer","Retail Manager",
                "Cloud Engineer","Automation Engineer"
            };
            return appleJobs;
        }

        else if (companyName == "Meta") {
            String metaJobs[] = {
                "React Developer","AR/VR Engineer",
                "Machine Learning Engineer",
                "Security Engineer","Growth Analyst",
                "Mobile Developer","Product Lead"
            };
            return metaJobs;
        }

        else if (companyName == "TCS") {
            String tcsJobs[] = {
                "System Engineer","Java Developer",
                "SAP Consultant","Automation Tester",
                "Network Engineer","IT Support Executive"
            };
            return tcsJobs;
        }

        else if (companyName == "Infosys") {
            String infosysJobs[] = {
                "Python Developer","Cloud Engineer",
                "Data Analyst","DevOps Engineer",
                "Business Analyst","QA Engineer"
            };
            return infosysJobs;
        }

        else if (companyName == "Wipro") {
            String wiproJobs[] = {
                "Cyber Security Analyst",
                "Cloud Engineer","Technical Architect",
                "Automation Tester","Project Manager"
            };
            return wiproJobs;
        }

        else if (companyName == "Accenture") {
            String accentureJobs[] = {
                "SAP Consultant","AI Engineer",
                "Business Analyst","System Engineer",
                "Scrum Master","IT Auditor"
            };
            return accentureJobs;
        }

        else if (companyName == "IBM") {
            String ibmJobs[] = {
                "Blockchain Developer","Data Scientist",
                "Cloud Architect","Research Engineer",
                "Mainframe Developer","Security Consultant"
            };
            return ibmJobs;
        }

        else if (companyName == "Oracle") {
            String oracleJobs[] = {
                "PLSQL Developer","Database Administrator",
                "Cloud Engineer","ERP Consultant",
                "Backend Developer"
            };
            return oracleJobs;
        }

        else if (companyName == "Capgemini") {
            String capgeminiJobs[] = {
                "Software Engineer","Java Developer",
                "DevOps Engineer","QA Tester",
                "Technical Lead"
            };
            return capgeminiJobs;
        }

        else if (companyName == "Cognizant") {
            String cognizantJobs[] = {
                "Programmer Analyst","Cloud Architect",
                "Automation Engineer","Security Analyst",
                "Project Manager"
            };
            return cognizantJobs;
        }

        else if (companyName == "Deloitte") {
            String deloitteJobs[] = {
                "Consultant","Risk Analyst",
                "Data Analyst","Cloud Engineer",
                "IT Auditor"
            };
            return deloitteJobs;
        }

        else if (companyName == "HCL") {
            String hclJobs[] = {
                "Software Developer","System Engineer",
                "QA Engineer","Network Administrator",
                "Support Executive"
            };
            return hclJobs;
        }

        else if (companyName == "Zoho") {
            String zohoJobs[] = {
                "Full Stack Developer","UI Designer",
                "Product Engineer","QA Engineer",
                "Technical Writer"
            };
            return zohoJobs;
        }

        else if (companyName == "Adobe") {
            String adobeJobs[] = {
                "UX Researcher","Frontend Engineer",
                "Cloud Developer","AI Engineer",
                "Product Designer"
            };
            return adobeJobs;
        }

        else if (companyName == "Salesforce") {
            String salesforceJobs[] = {
                "Salesforce Developer","Apex Developer",
                "Cloud Consultant","Business Analyst",
                "CRM Specialist"
            };
            return salesforceJobs;
        }

        else if (companyName == "Intel") {
            String intelJobs[] = {
                "Chip Design Engineer",
                "Embedded Developer",
                "AI Engineer",
                "Firmware Engineer",
                "Hardware Architect"
            };
            return intelJobs;
        }

        else if (companyName == "NVIDIA") {
            String nvidiaJobs[] = {
                "GPU Architect","Deep Learning Engineer",
                "Graphics Engineer","Research Scientist"
            };
            return nvidiaJobs;
        }

        else if (companyName == "Samsung") {
            String samsungJobs[] = {
                "Android Engineer","Electronics Engineer",
                "Cloud Developer","QA Engineer"
            };
            return samsungJobs;
        }

        else if (companyName == "Flipkart") {
            String flipkartJobs[] = {
                "Ecommerce Manager","Backend Developer",
                "Mobile Developer","Operations Lead"
            };
            return flipkartJobs;
        }

        else if (companyName == "Paytm") {
            String paytmJobs[] = {
                "Mobile App Developer",
                "Fintech Analyst",
                "Cloud Engineer",
                "Security Engineer"
            };
            return paytmJobs;
        }

        else if (companyName == "Uber") {
            String uberJobs[] = {
                "Ride Operations Manager",
                "Backend Engineer",
                "Data Scientist",
                "Mobile Developer"
            };
            return uberJobs;
        }

        else if (companyName == "Ola") {
            String olaJobs[] = {
                "Fleet Operations Manager",
                "Backend Developer",
                "Android Developer",
                "Growth Executive"
            };
            return olaJobs;
        }


		        else if (companyName == "Swiggy") {
            String swiggyJobs[] = {
                "Delivery Operations Manager",
                "Backend Engineer",
                "Mobile App Developer",
                "Restaurant Partner Manager",
                "Data Analyst"
            };
            return swiggyJobs;
        }

        else if (companyName == "Zomato") {
            String zomatoJobs[] = {
                "City Operations Lead",
                "Backend Developer",
                "Frontend Developer",
                "Growth Manager",
                "QA Engineer"
            };
            return zomatoJobs;
        }

        else if (companyName == "Razorpay") {
            String razorpayJobs[] = {
                "Payment Gateway Engineer",
                "Backend Engineer",
                "Risk Analyst",
                "Security Specialist",
                "DevOps Engineer"
            };
            return razorpayJobs;
        }

        else if (companyName == "Freshworks") {
            String freshworksJobs[] = {
                "SaaS Product Developer",
                "Customer Success Manager",
                "Frontend Engineer",
                "Automation Tester"
            };
            return freshworksJobs;
        }

        else if (companyName == "PayPal") {
            String paypalJobs[] = {
                "Fraud Detection Analyst",
                "Backend Developer",
                "Cloud Architect",
                "Mobile Developer",
                "Product Owner"
            };
            return paypalJobs;
        }

        else if (companyName == "Cisco") {
            String ciscoJobs[] = {
                "Network Security Engineer",
                "Cloud Networking Specialist",
                "Technical Support Engineer",
                "System Architect"
            };
            return ciscoJobs;
        }

        else if (companyName == "HP") {
            String hpJobs[] = {
                "Printer Firmware Engineer",
                "IT Support Specialist",
                "Hardware Test Engineer",
                "Supply Chain Analyst"
            };
            return hpJobs;
        }

        else if (companyName == "Dell") {
            String dellJobs[] = {
                "Infrastructure Engineer",
                "Storage Specialist",
                "Cloud Operations Manager",
                "Technical Consultant"
            };
            return dellJobs;
        }

        else if (companyName == "LinkedIn") {
            String linkedinJobs[] = {
                "Talent Solutions Manager",
                "Backend Engineer",
                "Frontend Engineer",
                "Data Scientist"
            };
            return linkedinJobs;
        }

        else if (companyName == "Twitter") {
            String twitterJobs[] = {
                "Content Moderation Lead",
                "Backend Developer",
                "Mobile Developer",
                "Security Analyst"
            };
            return twitterJobs;
        }

        else if (companyName == "Snapchat") {
            String snapchatJobs[] = {
                "AR Lens Developer",
                "Backend Engineer",
                "UX Designer"
            };
            return snapchatJobs;
        }

        else if (companyName == "Spotify") {
            String spotifyJobs[] = {
                "Music Recommendation Engineer",
                "Backend Developer",
                "Android Developer",
                "Data Scientist"
            };
            return spotifyJobs;
        }

        else if (companyName == "Netflix") {
            String netflixJobs[] = {
                "Streaming Platform Engineer",
                "Cloud Reliability Engineer",
                "Backend Developer",
                "Content Delivery Specialist"
            };
            return netflixJobs;
        }

        else if (companyName == "Tesla") {
            String teslaJobs[] = {
                "Autopilot Engineer",
                "Battery Systems Engineer",
                "Embedded Developer",
                "Manufacturing Engineer"
            };
            return teslaJobs;
        }

        else if (companyName == "SpaceX") {
            String spacexJobs[] = {
                "Rocket Propulsion Engineer",
                "Flight Software Engineer",
                "Avionics Engineer",
                "Mission Control Specialist"
            };
            return spacexJobs;
        }

        else if (companyName == "Qualcomm") {
            String qualcommJobs[] = {
                "Chipset Engineer",
                "Firmware Developer",
                "Wireless Protocol Engineer",
                "Hardware Validation Engineer"
            };
            return qualcommJobs;
        }

        else if (companyName == "SAP") {
            String sapJobs[] = {
                "SAP ABAP Developer",
                "ERP Functional Consultant",
                "Cloud Integration Specialist"
            };
            return sapJobs;
        }

        else if (companyName == "Siemens") {
            String siemensJobs[] = {
                "Industrial Automation Engineer",
                "PLC Programmer",
                "Electrical Design Engineer",
                "Project Engineer"
            };
            return siemensJobs;
        }

        else if (companyName == "Goldman Sachs") {
            String goldmanJobs[] = {
                "Quantitative Analyst",
                "Risk Management Associate",
                "Financial Software Engineer",
                "Investment Banking Analyst"
            };
            return goldmanJobs;
        }

        else if (companyName == "JPMorgan") {
            String jpJobs[] = {
                "Investment Banking Associate",
                "Financial Data Analyst",
                "Cloud Engineer",
                "Security Specialist"
            };
            return jpJobs;
        }

        else if (companyName == "Morgan Stanley") {
            String morganJobs[] = {
                "Equity Research Analyst",
                "Risk Analyst",
                "Software Engineer",
                "Technology Consultant"
            };
            return morganJobs;
        }

        else if (companyName == "EY") {
            String eyJobs[] = {
                "Audit Associate",
                "Tax Consultant",
                "Data Analytics Consultant",
                "IT Risk Advisor"
            };
            return eyJobs;
        }

        else if (companyName == "KPMG") {
            String kpmgJobs[] = {
                "Financial Auditor",
                "Cyber Security Consultant",
                "Business Advisory Analyst",
                "Technology Risk Consultant"
            };
            return kpmgJobs;
        }

        else if (companyName == "PwC") {
            String pwcJobs[] = {
                "Strategy Consultant",
                "Forensic Analyst",
                "Cloud Transformation Lead",
                "IT Compliance Officer"
            };
            return pwcJobs;
        }
		
		        else if (companyName == "L&T") {
            String ltJobs[] = {
                "Civil Site Engineer",
                "Mechanical Design Engineer",
                "Project Planning Manager",
                "Construction Supervisor"
            };
            return ltJobs;
        }

        else if (companyName == "Tech Mahindra") {
            String techmJobs[] = {
                "Telecom Software Engineer",
                "Cloud Support Engineer",
                "Automation Specialist",
                "Service Delivery Manager"
            };
            return techmJobs;
        }

        else if (companyName == "Mindtree") {
            String mindtreeJobs[] = {
                "Digital Transformation Consultant",
                "Frontend Developer",
                "Backend Developer",
                "QA Automation Engineer"
            };
            return mindtreeJobs;
        }

        else if (companyName == "Bosch") {
            String boschJobs[] = {
                "Automotive Embedded Engineer",
                "IoT Solutions Architect",
                "Hardware Design Engineer",
                "Robotics Engineer"
            };
            return boschJobs;
        }

        else if (companyName == "Hitachi") {
            String hitachiJobs[] = {
                "Railway Systems Engineer",
                "Power Electronics Engineer",
                "Industrial IoT Developer",
                "Control Systems Specialist"
            };
            return hitachiJobs;
        }

        else if (companyName == "Panasonic") {
            String panasonicJobs[] = {
                "Consumer Electronics Engineer",
                "Embedded Firmware Developer",
                "Quality Assurance Lead"
            };
            return panasonicJobs;
        }

        else if (companyName == "Philips") {
            String philipsJobs[] = {
                "Medical Device Engineer",
                "Healthcare Data Analyst",
                "Clinical Application Specialist",
                "Biomedical Engineer"
            };
            return philipsJobs;
        }

        else if (companyName == "PayU") {
            String payuJobs[] = {
                "Fintech Backend Engineer",
                "Payment Security Analyst",
                "Mobile App Developer",
                "Risk Operations Manager"
            };
            return payuJobs;
        }

        else if (companyName == "MakeMyTrip") {
            String mmtJobs[] = {
                "Travel Operations Executive",
                "Backend Developer",
                "UX Designer",
                "Revenue Analyst"
            };
            return mmtJobs;
        }

        else if (companyName == "BookMyShow") {
            String bmsJobs[] = {
                "Event Operations Manager",
                "Backend Developer",
                "Mobile Developer",
                "Digital Marketing Executive"
            };
            return bmsJobs;
        }

        else if (companyName == "Nykaa") {
            String nykaaJobs[] = {
                "Beauty Product Manager",
                "Ecommerce Analyst",
                "Frontend Developer",
                "Inventory Planner"
            };
            return nykaaJobs;
        }

        else if (companyName == "Meesho") {
            String meeshoJobs[] = {
                "Marketplace Operations Manager",
                "Backend Developer",
                "Growth Hacker",
                "Supply Chain Executive"
            };
            return meeshoJobs;
        }

        else if (companyName == "Upstox") {
            String upstoxJobs[] = {
                "Stock Trading Platform Engineer",
                "Risk Compliance Analyst",
                "Backend Developer",
                "Mobile Developer"
            };
            return upstoxJobs;
        }

        else if (companyName == "Groww") {
            String growwJobs[] = {
                "Investment Platform Engineer",
                "Frontend Developer",
                "Data Scientist",
                "Product Analyst"
            };
            return growwJobs;
        }

        else if (companyName == "Zerodha") {
            String zerodhaJobs[] = {
                "Trading Systems Engineer",
                "Financial Data Analyst",
                "Backend Developer",
                "Customer Support Executive"
            };
            return zerodhaJobs;
        }

        else if (companyName == "RedHat") {
            String redhatJobs[] = {
                "Linux Kernel Developer",
                "OpenShift Engineer",
                "Cloud Infrastructure Engineer"
            };
            return redhatJobs;
        }

        else if (companyName == "VMware") {
            String vmwareJobs[] = {
                "Virtualization Engineer",
                "Cloud Automation Engineer",
                "Network Virtualization Specialist"
            };
            return vmwareJobs;
        }

        else if (companyName == "Atlassian") {
            String atlassianJobs[] = {
                "Jira Platform Engineer",
                "Product Designer",
                "DevOps Specialist"
            };
            return atlassianJobs;
        }

        else if (companyName == "Dropbox") {
            String dropboxJobs[] = {
                "Storage Systems Engineer",
                "Backend Developer",
                "Security Engineer"
            };
            return dropboxJobs;
        }

        else if (companyName == "Airbnb") {
            String airbnbJobs[] = {
                "Hospitality Operations Manager",
                "Frontend Developer",
                "Backend Developer"
            };
            return airbnbJobs;
        }

        else if (companyName == "eBay") {
            String ebayJobs[] = {
                "Marketplace Analyst",
                "Backend Developer",
                "Fraud Prevention Specialist"
            };
            return ebayJobs;
        }

        else if (companyName == "Tata Motors") {
            String tataMotorsJobs[] = {
                "Automotive Design Engineer",
                "Vehicle Testing Engineer",
                "Manufacturing Engineer"
            };
            return tataMotorsJobs;
        }

        else if (companyName == "Mahindra") {
            String mahindraJobs[] = {
                "Agritech Engineer",
                "Automobile Design Engineer",
                "Plant Operations Manager"
            };
            return mahindraJobs;
        }

        else if (companyName == "Bajaj Finserv") {
            String bajajJobs[] = {
                "Loan Processing Officer",
                "Backend Developer",
                "Risk Analyst"
            };
            return bajajJobs;
        }

        else if (companyName == "ICICI Bank") {
            String iciciJobs[] = {
                "Banking Operations Executive",
                "Financial Analyst",
                "IT Systems Engineer"
            };
            return iciciJobs;
        }
		
		        else if (companyName == "HDFC Bank") {
            String hdfcJobs[] = {
                "Retail Banking Executive",
                "Credit Risk Analyst",
                "Relationship Manager"
            };
            return hdfcJobs;
        }

        else if (companyName == "Axis Bank") {
            String axisJobs[] = {
                "Loan Operations Officer",
                "Wealth Manager",
                "Digital Banking Analyst"
            };
            return axisJobs;
        }

        else if (companyName == "OYO") {
            String oyoJobs[] = {
                "Hotel Operations Manager",
                "Channel Sales Executive",
                "Backend Developer"
            };
            return oyoJobs;
        }

        else if (companyName == "Walmart") {
            String walmartJobs[] = {
                "Retail Store Manager",
                "Supply Chain Analyst",
                "Backend Engineer",
                "Inventory Control Specialist"
            };
            return walmartJobs;
        }

        else if (companyName == "Target") {
            String targetJobs[] = {
                "Retail Merchandiser",
                "Store Operations Manager",
                "Data Analyst"
            };
            return targetJobs;
        }

        else if (companyName == "CRED") {
            String credJobs[] = {
                "Fintech Product Manager",
                "Backend Developer",
                "Mobile App Engineer",
                "Credit Risk Analyst"
            };
            return credJobs;
        }

        else if (companyName == "Dream11") {
            String dream11Jobs[] = {
                "Fantasy Sports Analyst",
                "Backend Engineer",
                "Frontend Developer",
                "Performance Marketing Lead"
            };
            return dream11Jobs;
        }

        else if (companyName == "CoinDCX") {
            String coindcxJobs[] = {
                "Crypto Research Analyst",
                "Blockchain Developer",
                "Security Auditor"
            };
            return coindcxJobs;
        }

        else if (companyName == "Polygon") {
            String polygonJobs[] = {
                "Web3 Engineer",
                "Smart Contract Developer",
                "Protocol Researcher"
            };
            return polygonJobs;
        }

        else if (companyName == "Cleartrip") {
            String cleartripJobs[] = {
                "Travel Consultant",
                "Backend Developer",
                "UI Designer"
            };
            return cleartripJobs;
        }

        else if (companyName == "Urban Company") {
            String urbanJobs[] = {
                "Service Partner Manager",
                "Operations Executive",
                "Growth Analyst"
            };
            return urbanJobs;
        }

        else if (companyName == "PolicyBazaar") {
            String policyJobs[] = {
                "Insurance Advisor",
                "Backend Engineer",
                "CRM Executive"
            };
            return policyJobs;
        }

        else if (companyName == "Delhivery") {
            String delhiveryJobs[] = {
                "Logistics Planner",
                "Warehouse Supervisor",
                "Backend Developer"
            };
            return delhiveryJobs;
        }

        else if (companyName == "Myntra") {
            String myntraJobs[] = {
                "Fashion Buyer",
                "Backend Engineer",
                "UX Designer"
            };
            return myntraJobs;
        }

        else if (companyName == "Snapdeal") {
            String snapdealJobs[] = {
                "Vendor Manager",
                "Backend Developer",
                "Operations Executive"
            };
            return snapdealJobs;
        }

        else if (companyName == "BigBasket") {
            String bigbasketJobs[] = {
                "Inventory Planner",
                "Backend Developer",
                "Supply Chain Manager"
            };
            return bigbasketJobs;
        }

        else if (companyName == "Unacademy") {
            String unacademyJobs[] = {
                "Online Educator",
                "Backend Developer",
                "Academic Counselor"
            };
            return unacademyJobs;
        }

        else if (companyName == "Vedantu") {
            String vedantuJobs[] = {
                "Live Class Instructor",
                "Backend Engineer",
                "Student Support Executive"
            };
            return vedantuJobs;
        }

        else if (companyName == "NoBroker") {
            String nobrokerJobs[] = {
                "Relationship Executive",
                "Backend Developer",
                "Field Sales Executive"
            };
            return nobrokerJobs;
        }

        else if (companyName == "CarDekho") {
            String cardekhoJobs[] = {
                "Automobile Evaluator",
                "Backend Developer",
                "Inventory Analyst"
            };
            return cardekhoJobs;
        }

        else if (companyName == "Cars24") {
            String cars24Jobs[] = {
                "Vehicle Inspection Engineer",
                "Backend Developer",
                "Operations Coordinator"
            };
            return cars24Jobs;
        }

        else if (companyName == "UpGrad") {
            String upgradJobs[] = {
                "Program Mentor",
                "Backend Developer",
                "Career Advisor"
            };
            return upgradJobs;
        }

        else if (companyName == "PhysicsWallah") {
            String pwJobs[] = {
                "Subject Expert",
                "Backend Developer",
                "Video Content Editor"
            };
            return pwJobs;
        }

        else if (companyName == "Tata Power") {
            String tataPowerJobs[] = {
                "Electrical Engineer",
                "Energy Analyst",
                "Plant Operations Supervisor"
            };
            return tataPowerJobs;
        }

        else if (companyName == "Reliance Jio") {
            String jioJobs[] = {
                "Telecom Network Engineer",
                "Fiber Technician",
                "Backend Developer"
            };
            return jioJobs;
        }
		
		        else if (companyName == "Airtel") {
            String airtelJobs[] = {
                "Telecom Operations Engineer",
                "RF Planning Engineer",
                "Customer Success Manager"
            };
            return airtelJobs;
        }

        else if (companyName == "Vodafone Idea") {
            String viJobs[] = {
                "Network Optimization Engineer",
                "Billing Operations Executive",
                "Backend Developer"
            };
            return viJobs;
        }

        else if (companyName == "Havells") {
            String havellsJobs[] = {
                "Electrical Design Engineer",
                "Production Supervisor",
                "Sales Executive"
            };
            return havellsJobs;
        }

        else if (companyName == "ITC") {
            String itcJobs[] = {
                "Supply Chain Executive",
                "Manufacturing Manager",
                "Brand Marketing Manager"
            };
            return itcJobs;
        }

        else if (companyName == "Asian Paints") {
            String asianPaintsJobs[] = {
                "Chemical Process Engineer",
                "Color Technology Specialist",
                "Territory Sales Officer"
            };
            return asianPaintsJobs;
        }

        else if (companyName == "Dr Reddys") {
            String drReddysJobs[] = {
                "Clinical Research Associate",
                "Pharmacovigilance Officer",
                "Regulatory Affairs Executive"
            };
            return drReddysJobs;
        }

        else if (companyName == "Sun Pharma") {
            String sunPharmaJobs[] = {
                "Medical Representative",
                "Quality Control Chemist",
                "Production Executive"
            };
            return sunPharmaJobs;
        }

        else if (companyName == "Cipla") {
            String ciplaJobs[] = {
                "Formulation Scientist",
                "Clinical Data Manager",
                "Manufacturing Supervisor"
            };
            return ciplaJobs;
        }

        else if (companyName == "Lupin") {
            String lupinJobs[] = {
                "R&D Scientist",
                "Pharmaceutical Analyst",
                "Plant Maintenance Engineer"
            };
            return lupinJobs;
        }

        else if (companyName == "Biocon") {
            String bioconJobs[] = {
                "Biotech Researcher",
                "Process Development Engineer",
                "Quality Assurance Executive"
            };
            return bioconJobs;
        }

        else if (companyName == "Amul") {
            String amulJobs[] = {
                "Dairy Technologist",
                "Supply Chain Coordinator",
                "Sales Distribution Executive"
            };
            return amulJobs;
        }

        else if (companyName == "Nestle") {
            String nestleJobs[] = {
                "Food Safety Officer",
                "Packaging Engineer",
                "Brand Executive"
            };
            return nestleJobs;
        }

        else if (companyName == "PepsiCo") {
            String pepsiJobs[] = {
                "Production Planning Manager",
                "Supply Chain Analyst",
                "Quality Control Supervisor"
            };
            return pepsiJobs;
        }

        else if (companyName == "CocaCola") {
            String cocaColaJobs[] = {
                "Beverage Production Executive",
                "Distribution Manager",
                "Sales Development Officer"
            };
            return cocaColaJobs;
        }

        else if (companyName == "Maruti Suzuki") {
            String marutiJobs[] = {
                "Automobile Design Engineer",
                "Assembly Line Supervisor",
                "Quality Testing Engineer"
            };
            return marutiJobs;
        }

        else if (companyName == "Hero MotoCorp") {
            String heroJobs[] = {
                "Vehicle Development Engineer",
                "Manufacturing Supervisor",
                "Supply Chain Planner"
            };
            return heroJobs;
        }

        else if (companyName == "TVS Motors") {
            String tvsJobs[] = {
                "Two Wheeler Design Engineer",
                "Plant Engineer",
                "Service Network Manager"
            };
            return tvsJobs;
        }

        else if (companyName == "Ashok Leyland") {
            String ashokJobs[] = {
                "Commercial Vehicle Engineer",
                "Production Manager",
                "Fleet Service Executive"
            };
            return ashokJobs;
        }

        else if (companyName == "Godrej") {
            String godrejJobs[] = {
                "Appliance Design Engineer",
                "Supply Chain Executive",
                "Retail Sales Manager"
            };
            return godrejJobs;
        }

        else if (companyName == "Britannia") {
            String britanniaJobs[] = {
                "Food Production Supervisor",
                "Brand Strategist",
                "Quality Assurance Officer"
            };
            return britanniaJobs;
        }

        else if (companyName == "Reliance Retail") {
            String relianceRetailJobs[] = {
                "Store Operations Manager",
                "Inventory Executive",
                "Retail Merchandising Analyst"
            };
            return relianceRetailJobs;
        }

        else if (companyName == "DMart") {
            String dmartJobs[] = {
                "Store Manager",
                "Warehouse Executive",
                "Retail Operations Executive"
            };
            return dmartJobs;
        }

        else if (companyName == "Apollo Hospitals") {
            String apolloJobs[] = {
                "Hospital Administrator",
                "Medical Lab Technician",
                "Nursing Supervisor"
            };
            return apolloJobs;
        }

        else if (companyName == "Fortis Healthcare") {
            String fortisJobs[] = {
                "Clinical Operations Manager",
                "Pharmacy Executive",
                "Healthcare Data Analyst"
            };
            return fortisJobs;
        }

        else if (companyName == "Max Healthcare") {
            String maxJobs[] = {
                "Medical Records Officer",
                "Patient Care Executive",
                "Healthcare IT Specialist"
            };
            return maxJobs;
        }
		
		        else if (companyName == "Medanta") {
            String medantaJobs[] = {
                "Hospital Operations Executive",
                "Clinical Data Coordinator",
                "Biomedical Technician"
            };
            return medantaJobs;
        }

        else if (companyName == "AIIMS") {
            String aiimsJobs[] = {
                "Research Fellow",
                "Lab Technician",
                "Hospital Administrator"
            };
            return aiimsJobs;
        }

        else if (companyName == "ISRO") {
            String isroJobs[] = {
                "Space Scientist",
                "Satellite Communication Engineer",
                "Launch Vehicle Engineer"
            };
            return isroJobs;
        }

        else if (companyName == "DRDO") {
            String drdoJobs[] = {
                "Defence Research Scientist",
                "Missile Systems Engineer",
                "Aerodynamics Analyst"
            };
            return drdoJobs;
        }

        else if (companyName == "HAL") {
            String halJobs[] = {
                "Aircraft Design Engineer",
                "Aerospace Manufacturing Engineer",
                "Flight Test Engineer"
            };
            return halJobs;
        }

        else if (companyName == "BEL") {
            String belJobs[] = {
                "Radar Systems Engineer",
                "Defence Electronics Engineer",
                "Quality Assurance Officer"
            };
            return belJobs;
        }

        else if (companyName == "BHEL") {
            String bhelJobs[] = {
                "Power Plant Engineer",
                "Boiler Design Engineer",
                "Thermal Systems Analyst"
            };
            return bhelJobs;
        }

        else if (companyName == "NTPC") {
            String ntpcJobs[] = {
                "Thermal Plant Operator",
                "Electrical Maintenance Engineer",
                "Energy Efficiency Analyst"
            };
            return ntpcJobs;
        }

        else if (companyName == "ONGC") {
            String ongcJobs[] = {
                "Petroleum Engineer",
                "Drilling Supervisor",
                "Reservoir Analyst"
            };
            return ongcJobs;
        }

        else if (companyName == "Coal India") {
            String coalJobs[] = {
                "Mining Engineer",
                "Geologist",
                "Safety Officer"
            };
            return coalJobs;
        }

        else if (companyName == "GAIL") {
            String gailJobs[] = {
                "Pipeline Engineer",
                "Gas Operations Executive",
                "Energy Trading Analyst"
            };
            return gailJobs;
        }

        else if (companyName == "IOCL") {
            String ioclJobs[] = {
                "Refinery Engineer",
                "Pipeline Operations Manager",
                "Chemical Process Engineer"
            };
            return ioclJobs;
        }

        else if (companyName == "BPCL") {
            String bpclJobs[] = {
                "Petroleum Refinery Supervisor",
                "Supply Chain Planner",
                "Quality Inspection Officer"
            };
            return bpclJobs;
        }

        else if (companyName == "HPCL") {
            String hpclJobs[] = {
                "Oil Depot Manager",
                "Process Safety Engineer",
                "Logistics Coordinator"
            };
            return hpclJobs;
        }

        else if (companyName == "Adani Group") {
            String adaniJobs[] = {
                "Port Operations Manager",
                "Renewable Energy Engineer",
                "Infrastructure Project Manager"
            };
            return adaniJobs;
        }

        else if (companyName == "Tata Steel") {
            String tataSteelJobs[] = {
                "Metallurgical Engineer",
                "Steel Plant Supervisor",
                "Industrial Safety Officer"
            };
            return tataSteelJobs;
        }

        else if (companyName == "JSW Steel") {
            String jswJobs[] = {
                "Blast Furnace Engineer",
                "Production Planning Executive",
                "Quality Control Manager"
            };
            return jswJobs;
        }

        else if (companyName == "Vedanta") {
            String vedantaJobs[] = {
                "Mining Operations Manager",
                "Environmental Compliance Officer",
                "Metals Analyst"
            };
            return vedantaJobs;
        }

        else if (companyName == "Tata Chemicals") {
            String tataChemJobs[] = {
                "Chemical Process Engineer",
                "Industrial Chemist",
                "Plant Maintenance Supervisor"
            };
            return tataChemJobs;
        }

        else if (companyName == "Pidilite") {
            String pidiliteJobs[] = {
                "Adhesives Formulation Scientist",
                "Production Engineer",
                "Product Marketing Manager"
            };
            return pidiliteJobs;
        }

        else if (companyName == "Hindustan Unilever") {
            String hulJobs[] = {
                "FMCG Brand Manager",
                "Supply Chain Analyst",
                "Manufacturing Excellence Engineer"
            };
            return hulJobs;
        }

        else if (companyName == "Procter & Gamble") {
            String pgJobs[] = {
                "Consumer Research Analyst",
                "Plant Operations Manager",
                "Quality Systems Engineer"
            };
            return pgJobs;
        }

        else if (companyName == "Dabur") {
            String daburJobs[] = {
                "Ayurvedic Product Specialist",
                "Packaging Engineer",
                "Territory Sales Manager"
            };
            return daburJobs;
        }

        else if (companyName == "Colgate") {
            String colgateJobs[] = {
                "Oral Care Product Developer",
                "Sales Operations Executive",
                "Manufacturing Supervisor"
            };
            return colgateJobs;
        }

        else if (companyName == "Tata Consumer Products") {
            String tataConsumerJobs[] = {
                "Beverage Production Executive",
                "Supply Chain Executive",
                "Brand Strategy Analyst"
            };
            return tataConsumerJobs;
        }
		
		        else if (companyName == "Sony") {
            String sonyJobs[] = {
                "Audio Systems Engineer",
                "Game Console Developer",
                "Digital Imaging Specialist"
            };
            return sonyJobs;
        }

        else if (companyName == "LG") {
            String lgJobs[] = {
                "Consumer Electronics Engineer",
                "Appliance Design Specialist",
                "Quality Testing Engineer"
            };
            return lgJobs;
        }

        else if (companyName == "Hyundai") {
            String hyundaiJobs[] = {
                "Automobile Assembly Engineer",
                "Vehicle Testing Specialist",
                "Supply Chain Planner"
            };
            return hyundaiJobs;
        }

        else if (companyName == "Kia") {
            String kiaJobs[] = {
                "Automotive Design Engineer",
                "Manufacturing Supervisor",
                "Service Operations Manager"
            };
            return kiaJobs;
        }

        else if (companyName == "Boeing") {
            String boeingJobs[] = {
                "Aerospace Design Engineer",
                "Flight Systems Analyst",
                "Aircraft Maintenance Planner"
            };
            return boeingJobs;
        }

        else if (companyName == "Airbus") {
            String airbusJobs[] = {
                "Aircraft Structural Engineer",
                "Avionics Systems Specialist",
                "Flight Test Analyst"
            };
            return airbusJobs;
        }

        else if (companyName == "Rolls Royce") {
            String rollsRoyceJobs[] = {
                "Jet Engine Design Engineer",
                "Propulsion Systems Analyst",
                "Maintenance Reliability Engineer"
            };
            return rollsRoyceJobs;
        }

        else if (companyName == "Shell") {
            String shellJobs[] = {
                "Energy Trading Analyst",
                "Offshore Drilling Engineer",
                "Process Safety Officer"
            };
            return shellJobs;
        }

        else if (companyName == "ExxonMobil") {
            String exxonJobs[] = {
                "Petroleum Exploration Geologist",
                "Refinery Process Engineer",
                "Energy Risk Analyst"
            };
            return exxonJobs;
        }

        else if (companyName == "Chevron") {
            String chevronJobs[] = {
                "Oil Field Operations Manager",
                "Chemical Process Engineer",
                "Reservoir Simulation Analyst"
            };
            return chevronJobs;
        }

        else if (companyName == "Pfizer") {
            String pfizerJobs[] = {
                "Drug Development Scientist",
                "Clinical Trials Manager",
                "Pharmaceutical Sales Executive"
            };
            return pfizerJobs;
        }

        else if (companyName == "Moderna") {
            String modernaJobs[] = {
                "Vaccine Research Scientist",
                "Biotech Process Engineer",
                "Clinical Data Analyst"
            };
            return modernaJobs;
        }

        else if (companyName == "Johnson & Johnson") {
            String jnjJobs[] = {
                "Medical Device Engineer",
                "Healthcare Compliance Officer",
                "Pharma Marketing Executive"
            };
            return jnjJobs;
        }

        else if (companyName == "3M") {
            String threeMJobs[] = {
                "Materials Science Engineer",
                "Industrial Product Designer",
                "Quality Systems Specialist"
            };
            return threeMJobs;
        }

        else if (companyName == "General Electric") {
            String geJobs[] = {
                "Power Systems Engineer",
                "Turbine Maintenance Specialist",
                "Industrial Automation Engineer"
            };
            return geJobs;
        }

        else if (companyName == "ABB") {
            String abbJobs[] = {
                "Robotics Automation Engineer",
                "Electrical Systems Designer",
                "Industrial Solutions Consultant"
            };
            return abbJobs;
        }

        else if (companyName == "Schneider Electric") {
            String schneiderJobs[] = {
                "Energy Management Engineer",
                "Smart Grid Specialist",
                "Control Systems Engineer"
            };
            return schneiderJobs;
        }

        else if (companyName == "Honeywell") {
            String honeywellJobs[] = {
                "Aerospace Systems Engineer",
                "Industrial Safety Analyst",
                "Automation Control Engineer"
            };
            return honeywellJobs;
        }

        else if (companyName == "Caterpillar") {
            String caterpillarJobs[] = {
                "Heavy Machinery Design Engineer",
                "Field Service Technician",
                "Supply Operations Manager"
            };
            return caterpillarJobs;
        }

        else if (companyName == "Ford") {
            String fordJobs[] = {
                "Automotive Software Engineer",
                "Vehicle Systems Architect",
                "Manufacturing Line Supervisor"
            };
            return fordJobs;
        }

        else if (companyName == "BMW") {
            String bmwJobs[] = {
                "Automobile Electronics Engineer",
                "Luxury Vehicle Designer",
                "Performance Testing Engineer"
            };
            return bmwJobs;
        }

        else if (companyName == "Audi") {
            String audiJobs[] = {
                "Automotive Systems Developer",
                "Vehicle Aerodynamics Engineer",
                "Production Quality Engineer"
            };
            return audiJobs;
        }

        else if (companyName == "Mercedes Benz") {
            String mercedesJobs[] = {
                "Automotive Embedded Engineer",
                "Advanced Mobility Researcher",
                "Manufacturing Excellence Lead"
            };
            return mercedesJobs;
        }

        else if (companyName == "Volvo") {
            String volvoJobs[] = {
                "Commercial Vehicle Engineer",
                "Sustainability Analyst",
                "Fleet Operations Specialist"
            };
            return volvoJobs;
        }

        else if (companyName == "Jaguar Land Rover") {
            String[] jlrJobs = {
                "Luxury Car Design Engineer",
                "Automotive Safety Engineer",
                "Production Strategy Manager"
            };
            return jlrJobs;
        }
        else {
            System.out.println(companyName + " not found");
        }

        return null;
    }

    public static void getJobNames(String[] jobs) {

        System.out.println("Fetching Job Names...");
        System.out.println("--------------------------------");

        if (jobs != null) {
            for (String job : jobs) {
                System.out.println(job);
            }
        }

        System.out.println("--------------------------------");
    }
}