class Hospital {


        public static String[] findDoctorsBySpecilization(String specialization) {
            System.out.println("invoked findDoctorsBySpecilization");


            if (specialization.equals("Cardiac Sciences")) {
                String cardiacSciencesDoctors[] = {
                    "Dr.Rajesh Sharma","Dr.Anil Kumar","Dr.Vikram Reddy","Dr.Sanjay Rao","Dr.Kiran Patel",
                    "Dr.Arjun Mehta","Dr.Manoj Verma","Dr.Deepak Nair","Dr.Harish Shetty","Dr.Naveen Prasad",
                    "Dr.Surya Narayan","Dr.Ajay Kulkarni","Dr.Rohit Desai","Dr.Mahesh Iyer","Dr.Pavan Kumar"
                };
                return cardiacSciencesDoctors;
            }


            else if (specialization.equals("Dental Science")) {
                String dentalScienceDoctors[] = {
                    "Dr.Priya Menon","Dr.Smitha Rao","Dr.Anusha Shetty","Dr.Kavya R","Dr.Ritika Jain",
                    "Dr.Nandini S","Dr.Pooja Sharma","Dr.Sneha Verma","Dr.Divya K","Dr.Aishwarya P",
                    "Dr.Megha S","Dr.Rashmi Rao","Dr.Shreya Patel","Dr.Nikita Reddy","Dr.Sindhu M"
                };
                return dentalScienceDoctors;
            }


            else if (specialization.equals("Dermatology")) {
                String dermatologyDoctors[] = {
                    "Dr.Yashwanth Rao","Dr.Anitha R","Dr.Rakshitha S","Dr.Gayathri N","Dr.Kiran B",
                    "Dr.Hema L","Dr.Akash M","Dr.Rohan S","Dr.Sanjay P","Dr.Varun K",
                    "Dr.Naveen R","Dr.Pranav T","Dr.Tejas H","Dr.Keerti J","Dr.Lavanya M"
                };
                return dermatologyDoctors;
            }


            else if (specialization.equals("Diabetology/Endocrinology")) {
                String diabetologyDoctors[] = {
                    "Dr.Satish Kumar","Dr.Chandan R","Dr.Ajay S","Dr.Murali Krishna","Dr.Bharath Reddy",
                    "Dr.Krishna Iyer","Dr.Sachin P","Dr.Harsha V","Dr.Vivek Anand","Dr.Suraj N",
                    "Dr.Ganesh Rao","Dr.Ravi Teja","Dr.Amit Sharma","Dr.Sandeep K","Dr.Neeraj Verma"
                };
                return diabetologyDoctors;
            }


            else if (specialization.equals("ENT")) {
                String entDoctors[] = {
                    "Dr.Gangadhar R","Dr.Vikas Rao","Dr.Mahendra S","Dr.Suresh B","Dr.Kiran Kumar",
                    "Dr.Raghav P","Dr.Shankar N","Dr.Ramesh K","Dr.Hemanth R","Dr.Pranay S",
                    "Dr.Vijay Kumar","Dr.Keshav M","Dr.Santosh R","Dr.Siddarth V","Dr.Nithin K"
                };
                return entDoctors;
            }


            else if (specialization.equals("Emergency and Trauma")) {
                String emergencyDoctors[] = {
                    "Dr.Abhishek Rao","Dr.Ramesh P","Dr.Harish M","Dr.Karthik B","Dr.Pradeep S",
                    "Dr.Sharan K","Dr.Manoj R","Dr.Rakesh T","Dr.Surendra V","Dr.Anand P",
                    "Dr.Gopal S","Dr.Vinod R","Dr.Naveen K","Dr.Deepak V","Dr.Suresh N"
                };
                return emergencyDoctors;
            }


            else if (specialization.equals("Foetal Medicine")) {
                String foetalMedicineDoctors[] = {
                    "Dr.Anjali Rao","Dr.Meena S","Dr.Kavitha R","Dr.Sunitha P","Dr.Lakshmi N",
                    "Dr.Rekha M","Dr.Shobha K","Dr.Renu Sharma","Dr.Nisha Iyer","Dr.Deepika R",
                    "Dr.Aarthi S","Dr.Bhavya M","Dr.Harini K","Dr.Priyanka S","Dr.Swati R"
                };
                return foetalMedicineDoctors;
            }


            else if (specialization.equals("Gastroenterology and Hepatobiliary Sciences")) {
                String gastroDoctors[] = {
                    "Dr.Arun Kumar","Dr.Sharath Babu","Dr.Ramesh Iyer","Dr.Vivekanand","Dr.Manjunath R",
                    "Dr.Hemant S","Dr.Suresh Rao","Dr.Prasad K","Dr.Nitin Verma","Dr.Ajay Rao",
                    "Dr.Rohini S","Dr.Shruthi M","Dr.Gopal R","Dr.Abhay Sharma","Dr.Karthik P"
                };
                return gastroDoctors;
            }


            else if (specialization.equals("General Surgery")) {
                String generalSurgeryDoctors[] = {
                    "Dr.Sunil R","Dr.Pradeep M","Dr.Ashok K","Dr.Dinesh Rao","Dr.Mohan R",
                    "Dr.Karthik S","Dr.Sharan P","Dr.Rakesh Iyer","Dr.Harsha K","Dr.Vishal R",
                    "Dr.Nikhil S","Dr.Samarth M","Dr.Ranjith K","Dr.Vinod P","Dr.Suresh N"
                };
                return generalSurgeryDoctors;
            }


            else if (specialization.equals("Haematology")) {
                String haematologyDoctors[] = {
                    "Dr.Kavya Sharma","Dr.Madhuri Rao","Dr.Swati Jain","Dr.Ritika S","Dr.Anusha R",
                    "Dr.Divya M","Dr.Priya K","Dr.Nandita V","Dr.Snehal P","Dr.Megha R",
                    "Dr.Shilpa S","Dr.Rachana T","Dr.Anita M","Dr.Sushma R","Dr.Pooja N"
                };
                return haematologyDoctors;
            }


            else if (specialization.equals("Infectious Diseases")) {
                String infectiousDoctors[] = {
                    "Dr.Rohit Sharma","Dr.Vivek Rao","Dr.Anil R","Dr.Suraj P","Dr.Kiran S",
                    "Dr.Abhay N","Dr.Manoj V","Dr.Nitin K","Dr.Sharath R","Dr.Pradeep M",
                    "Dr.Rajiv S","Dr.Vinay P","Dr.Deepak T","Dr.Harsha K","Dr.Girish R"
                };
                return infectiousDoctors;
            }


            else if (specialization.equals("Infertility medicine")) {
                String infertilityDoctors[] = {
                    "Dr.Amrita Rao","Dr.Nisha S","Dr.Swathi M","Dr.Kavitha P","Dr.Priyanka R",
                    "Dr.Anjali M","Dr.Harini S","Dr.Sindhu R","Dr.Megha K","Dr.Divya P",
                    "Dr.Lavanya S","Dr.Shruthi R","Dr.Rohini M","Dr.Nandini P","Dr.Sneha R"
                };
                return infertilityDoctors;
            }


            else if (specialization.equals("Internal Medicine")) {
                String internalMedicineDoctors[] = {
                    "Dr.Ramesh Kumar","Dr.Suresh Reddy","Dr.Harish Nair","Dr.Pradeep Rao","Dr.Mahesh R",
                    "Dr.Anand Kumar","Dr.Santosh P","Dr.Vikas Sharma","Dr.Ajay Reddy","Dr.Girish N",
                    "Dr.Vivek Sharma","Dr.Karthik Rao","Dr.Ravi Shankar","Dr.Sandeep R","Dr.Naveen Kumar"
                };
                return internalMedicineDoctors;
            }


            else if (specialization.equals("Mental Health and Behavioural Sciences")) {
                String mentalHealthDoctors[] = {
                    "Dr.Shraddha Rao","Dr.Meera Sharma","Dr.Pooja Nair","Dr.Anjali Verma","Dr.Ritu Jain",
                    "Dr.Komal S","Dr.Swathi Rao","Dr.Deepika N","Dr.Nandita Sharma","Dr.Smriti P",
                    "Dr.Abhilasha R","Dr.Rashmi N","Dr.Anusha P","Dr.Kavita Rao","Dr.Sanjana S"
                };
                return mentalHealthDoctors;
            }


            else if (specialization.equals("Nephrology")) {
                String nephrologyDoctors[] = {
                    "Dr.Abhishek Nair","Dr.Sachin Rao","Dr.Nikhil Sharma","Dr.Vivek Reddy","Dr.Anil Kumar R",
                    "Dr.Manoj Sharma","Dr.Rahul S","Dr.Karthik P","Dr.Girish Kumar","Dr.Surendra N",
                    "Dr.Prakash R","Dr.Harish Kumar","Dr.Naveen P","Dr.Rajeev R","Dr.Ajay Nair"
                };
                return nephrologyDoctors;
            }


            else if (specialization.equals("Neurointerventional Radiology")) {
                String neuroRadiologyDoctors[] = {
                    "Dr.Raghavendra Rao","Dr.Sharan Kumar","Dr.Vinod Reddy","Dr.Nitin Rao","Dr.Pradeep Kumar",
                    "Dr.Karthik Rao","Dr.Rohit Sharma","Dr.Anand Nair","Dr.Mahesh Reddy","Dr.Suraj Kumar",
                    "Dr.Ganesh Rao","Dr.Sunil Kumar","Dr.Vivek N","Dr.Sandeep R","Dr.Hemant Rao"
                };
                return neuroRadiologyDoctors;
            }


            else if (specialization.equals("Neurology")) {
                String neurologyDoctors[] = {
                    "Dr.Kiran Reddy","Dr.Sachin Rao N","Dr.Amit Verma","Dr.Rajiv Nair","Dr.Pradeep S Kumar",
                    "Dr.Vikram Rao","Dr.Surendra Kumar","Dr.Manoj Reddy","Dr.Abhay Sharma N","Dr.Ravi Shankar N",
                    "Dr.Karthik Sharma","Dr.Naveen Kumar R","Dr.Sharath Reddy","Dr.Deepak Rao","Dr.Anil Nair"
                };
                return neurologyDoctors;
            }


            else if (specialization.equals("Neurosurgery")) {
                String neurosurgeryDoctors[] = {
                    "Dr.Vivek Rao N","Dr.Rohit Sharma N","Dr.Kiran Kumar N","Dr.Pradeep Rao N","Dr.Ajay Kumar N",
                    "Dr.Nitin Sharma N","Dr.Sachin Kumar N","Dr.Manoj Sharma N","Dr.Anil Rao N","Dr.Ramesh Sharma N",
                    "Dr.Girish Rao N","Dr.Sunil Sharma N","Dr.Karthik Nair N","Dr.Sharan Rao N","Dr.Vinod Kumar N"
                };
                return neurosurgeryDoctors;
            }
			
			            else if (specialization.equals("Obstetrics and Gynaecology")) {
                String obstetricsDoctors[] = {
                    "Dr.Anjana Rao","Dr.Sujatha Menon","Dr.Kavitha Sharma","Dr.Meera Nair","Dr.Priyanka Reddy",
                    "Dr.Sindhu Thomas","Dr.Latha Iyer","Dr.Nandini Rao","Dr.Shilpa Menon","Dr.Renuka S",
                    "Dr.Deepthi Kumar","Dr.Aishwarya Nair","Dr.Rashmi Rao","Dr.Sneha Kulkarni","Dr.Divya Prasad"
                };
                return obstetricsDoctors;
            }


            else if (specialization.equals("Oncology")) {
                String oncologyDoctors[] = {
                    "Dr.Arun Prakash","Dr.Rohit Verma","Dr.Kiran Shetty","Dr.Vivek Menon","Dr.Nikhil Rao",
                    "Dr.Sharath Kumar","Dr.Ajay Nair","Dr.Mahesh Reddy","Dr.Sunil Prasad","Dr.Hemant Rao",
                    "Dr.Prasad Kulkarni","Dr.Girish Sharma","Dr.Anil Thomas","Dr.Sachin Menon","Dr.Deepak Rao"
                };
                return oncologyDoctors;
            }


            else if (specialization.equals("Ophthalmology")) {
                String ophthalmologyDoctors[] = {
                    "Dr.Vinay Rao","Dr.Rakesh Sharma","Dr.Anand Kumar","Dr.Sandeep Reddy","Dr.Nitin Prasad",
                    "Dr.Karthik Menon","Dr.Sunil Rao","Dr.Gopal Sharma","Dr.Rajiv Nair","Dr.Harsha Kumar",
                    "Dr.Abhishek Rao","Dr.Manoj Sharma","Dr.Pradeep Kumar","Dr.Ravi Menon","Dr.Vishal Rao"
                };
                return ophthalmologyDoctors;
            }


            else if (specialization.equals("Organ Transplant")) {
                String organTransplantDoctors[] = {
                    "Dr.Suraj Menon","Dr.Kiran Rao","Dr.Ajay Prasad","Dr.Rohit Nair","Dr.Anil Kumar T",
                    "Dr.Mahesh Rao","Dr.Santosh Sharma","Dr.Naveen Menon","Dr.Deepak Prasad","Dr.Girish Rao",
                    "Dr.Hemant Sharma","Dr.Ramesh Menon","Dr.Karthik Rao T","Dr.Sharath Prasad","Dr.Vinod Kumar"
                };
                return organTransplantDoctors;
            }


            else if (specialization.equals("Orthopaedics")) {
                String orthopaedicsDoctors[] = {
                    "Dr.Gangadhar Rao","Dr.Vikas Sharma","Dr.Mahendra Prasad","Dr.Suresh Menon","Dr.Kiran Kumar O",
                    "Dr.Raghav Rao","Dr.Shankar Sharma","Dr.Ramesh Kumar O","Dr.Hemanth Rao","Dr.Pranay Menon",
                    "Dr.Vijay Kumar O","Dr.Keshav Rao","Dr.Santosh Kumar O","Dr.Siddarth Menon","Dr.Nithin Rao"
                };
                return orthopaedicsDoctors;
            }


            else if (specialization.equals("Paediatrics")) {
                String paediatricsDoctors[] = {
                    "Dr.Anjali Rao P","Dr.Meena Sharma","Dr.Kavitha Rao P","Dr.Sunitha Menon","Dr.Lakshmi Kumar",
                    "Dr.Rekha Rao","Dr.Shobha Menon","Dr.Renu Sharma P","Dr.Nisha Rao","Dr.Deepika Menon",
                    "Dr.Aarthi Rao","Dr.Bhavya Sharma","Dr.Harini Rao P","Dr.Priyanka Menon","Dr.Swati Rao"
                };
                return paediatricsDoctors;
            }


            else if (specialization.equals("Physiotherapy and Rehabilitation")) {
                String physiotherapyDoctors[] = {
                    "Dr.Akshay Rao","Dr.Naveen Sharma","Dr.Harish Menon","Dr.Kiran Prasad","Dr.Vivek Rao P",
                    "Dr.Manoj Kumar","Dr.Rohit Sharma P","Dr.Anil Rao P","Dr.Surendra Menon","Dr.Prakash Rao",
                    "Dr.Ganesh Kumar","Dr.Sunil Sharma P","Dr.Karthik Rao P","Dr.Sharan Kumar P","Dr.Vinod Rao"
                };
                return physiotherapyDoctors;
            }


            else if (specialization.equals("Plastic and Reconstructive Surgery")) {
                String plasticSurgeryDoctors[] = {
                    "Dr.Abhay Rao","Dr.Rahul Sharma","Dr.Kiran Menon","Dr.Vivek Kumar","Dr.Nitin Rao P",
                    "Dr.Sachin Sharma P","Dr.Manoj Rao P","Dr.Anil Menon","Dr.Ramesh Kumar P","Dr.Girish Rao P",
                    "Dr.Sunil Kumar P","Dr.Karthik Menon P","Dr.Sharath Rao P","Dr.Vinod Sharma","Dr.Deepak Kumar"
                };
                return plasticSurgeryDoctors;
            }


            else if (specialization.equals("Pulmonology")) {
                String pulmonologyDoctors[] = {
                    "Dr.Suraj Kumar P","Dr.Kiran Rao Pul","Dr.Ajay Sharma","Dr.Rohit Kumar P","Dr.Anil Menon P",
                    "Dr.Mahesh Sharma P","Dr.Santosh Rao","Dr.Naveen Kumar P","Dr.Deepak Rao P","Dr.Girish Kumar P",
                    "Dr.Hemant Rao P","Dr.Ramesh Kumar Pul","Dr.Karthik Rao Pul","Dr.Sharath Kumar P","Dr.Vinod Rao Pul"
                };
                return pulmonologyDoctors;
            }


            else if (specialization.equals("Radiology")) {
                String radiologyDoctors[] = {
                    "Dr.Sunil Rao R","Dr.Pradeep Sharma","Dr.Ashok Kumar R","Dr.Dinesh Rao R","Dr.Mohan Sharma",
                    "Dr.Karthik Rao R","Dr.Sharan Kumar R","Dr.Rakesh Rao R","Dr.Harsha Kumar R","Dr.Vishal Rao R",
                    "Dr.Nikhil Kumar R","Dr.Samarth Rao","Dr.Ranjith Kumar R","Dr.Vinod Rao R","Dr.Suresh Kumar R"
                };
                return radiologyDoctors;
            }


            else if (specialization.equals("Rheumatology")) {
                String rheumatologyDoctors[] = {
                    "Dr.Kavya Rao R","Dr.Madhuri Sharma","Dr.Swati Rao R","Dr.Ritika Kumar","Dr.Anusha Rao R",
                    "Dr.Divya Sharma R","Dr.Priya Rao R","Dr.Nandita Sharma R","Dr.Snehal Rao","Dr.Megha Kumar",
                    "Dr.Shilpa Rao R","Dr.Rachana Kumar","Dr.Anita Rao R","Dr.Sushma Kumar","Dr.Pooja Rao R"
                };
                return rheumatologyDoctors;
            }


            else if (specialization.equals("Support Specialties")) {
                String supportDoctors[] = {
                    "Dr.Rohit Rao S","Dr.Vivek Sharma S","Dr.Anil Rao S","Dr.Suraj Kumar S","Dr.Kiran Sharma S",
                    "Dr.Abhay Rao S","Dr.Manoj Kumar S","Dr.Nitin Rao S","Dr.Sharath Kumar S","Dr.Pradeep Rao S",
                    "Dr.Rajiv Kumar S","Dr.Vinay Rao S","Dr.Deepak Kumar S","Dr.Harsha Rao S","Dr.Girish Kumar S"
                };
                return supportDoctors;
            }


            else if (specialization.equals("Thoracic Surgery")) {
                String thoracicDoctors[] = {
                    "Dr.Amresh Rao","Dr.Kunal Sharma","Dr.Rohit Menon T","Dr.Vivek Rao T","Dr.Nitin Kumar T",
                    "Dr.Sachin Rao T","Dr.Manoj Kumar T","Dr.Anil Rao T","Dr.Ramesh Kumar T","Dr.Girish Rao T",
                    "Dr.Sunil Kumar T","Dr.Karthik Rao T2","Dr.Sharan Rao T","Dr.Vinod Kumar T","Dr.Deepak Rao T"
                };
                return thoracicDoctors;
            }


            else if (specialization.equals("Transfusion Medicine")) {
                String transfusionDoctors[] = {
                    "Dr.Abhishek Rao T","Dr.Rahul Sharma T","Dr.Kiran Rao T","Dr.Vivek Sharma T","Dr.Nitin Rao T",
                    "Dr.Sachin Sharma T","Dr.Manoj Rao T","Dr.Anil Sharma T","Dr.Ramesh Rao T","Dr.Girish Sharma T",
                    "Dr.Sunil Rao T","Dr.Karthik Sharma T","Dr.Sharath Rao T","Dr.Vinod Sharma T","Dr.Deepak Rao T2"
                };
                return transfusionDoctors;
            }


            else if (specialization.equals("Urology")) {
                String urologyDoctors[] = {
                    "Dr.Suraj Rao U","Dr.Kiran Sharma U","Dr.Ajay Rao U","Dr.Rohit Sharma U","Dr.Anil Rao U",
                    "Dr.Mahesh Sharma U","Dr.Santosh Rao U","Dr.Naveen Sharma U","Dr.Deepak Rao U","Dr.Girish Sharma U",
                    "Dr.Hemant Rao U","Dr.Ramesh Sharma U","Dr.Karthik Rao U","Dr.Sharath Sharma U","Dr.Vinod Rao U"
                };
                return urologyDoctors;
            }


            else if (specialization.equals("Endocrine Surgery")) {
                String endocrineDoctors[] = {
                    "Dr.Abhay Rao E","Dr.Rahul Sharma E","Dr.Kiran Rao E","Dr.Vivek Sharma E","Dr.Nitin Rao E",
                    "Dr.Sachin Sharma E","Dr.Manoj Rao E","Dr.Anil Sharma E","Dr.Ramesh Rao E","Dr.Girish Sharma E",
                    "Dr.Sunil Rao E","Dr.Karthik Sharma E","Dr.Sharath Rao E","Dr.Vinod Sharma E","Dr.Deepak Rao E"
                };
                return endocrineDoctors;
            }


            else if (specialization.equals("Vascular Surgery")) {
                String vascularDoctors[] = {
                    "Dr.Amarnath Rao","Dr.Kunal Sharma V","Dr.Rohit Menon V","Dr.Vivek Rao V","Dr.Nitin Kumar V",
                    "Dr.Sachin Rao V","Dr.Manoj Kumar V","Dr.Anil Rao V","Dr.Ramesh Kumar V","Dr.Girish Rao V",
                    "Dr.Sunil Kumar V","Dr.Karthik Rao V","Dr.Sharan Rao V","Dr.Vinod Kumar V","Dr.Deepak Rao V"
                };
                return vascularDoctors;
            }


            else if (specialization.equals("Liver Transplant and Hepatobiliary Sciences")) {
                String liverDoctors[] = {
                    "Dr.Surya Rao L","Dr.Kiran Sharma L","Dr.Ajay Rao L","Dr.Rohit Sharma L","Dr.Anil Rao L",
                    "Dr.Mahesh Sharma L","Dr.Santosh Rao L","Dr.Naveen Sharma L","Dr.Deepak Rao L","Dr.Girish Sharma L",
                    "Dr.Hemant Rao L","Dr.Ramesh Sharma L","Dr.Karthik Rao L","Dr.Sharath Sharma L","Dr.Vinod Rao L"
                };
                return liverDoctors;
            }


            else if (specialization.equals("Palliative Medicine")) {
                String palliativeDoctors[] = {
                    "Dr.Abhay Rao P2","Dr.Rahul Sharma P2","Dr.Kiran Rao P2","Dr.Vivek Sharma P2","Dr.Nitin Rao P2",
                    "Dr.Sachin Sharma P2","Dr.Manoj Rao P2","Dr.Anil Sharma P2","Dr.Ramesh Rao P2","Dr.Girish Sharma P2",
                    "Dr.Sunil Rao P2","Dr.Karthik Sharma P2","Dr.Sharath Rao P2","Dr.Vinod Sharma P2","Dr.Deepak Rao P2"
                };
                return palliativeDoctors;
            }


            else if (specialization.equals("Medical Genetics")) {
                String geneticsDoctors[] = {
                    "Dr.Amrita Rao G","Dr.Nisha Sharma G","Dr.Swathi Rao G","Dr.Kavitha Sharma G","Dr.Priyanka Rao G",
                    "Dr.Anjali Sharma G","Dr.Harini Rao G","Dr.Sindhu Sharma G","Dr.Megha Rao G","Dr.Divya Sharma G",
                    "Dr.Lavanya Rao G","Dr.Shruthi Sharma G","Dr.Rohini Rao G","Dr.Nandini Sharma G","Dr.Sneha Rao G"
                };
                return geneticsDoctors;
            }


            else if (specialization.equals("Pain and Palliative Medicine")) {
                String painDoctors[] = {
                    "Dr.Abhishek Rao PP","Dr.Rahul Sharma PP","Dr.Kiran Rao PP","Dr.Vivek Sharma PP","Dr.Nitin Rao PP",
                    "Dr.Sachin Sharma PP","Dr.Manoj Rao PP","Dr.Anil Sharma PP","Dr.Ramesh Rao PP","Dr.Girish Sharma PP",
                    "Dr.Sunil Rao PP","Dr.Karthik Sharma PP","Dr.Sharath Rao PP","Dr.Vinod Sharma PP","Dr.Deepak Rao PP"
                };
                return painDoctors;
            }


            else if (specialization.equals("Geriatric Medicine")) {
                String geriatricDoctors[] = {
                    "Dr.Suraj Rao GM","Dr.Kiran Sharma GM","Dr.Ajay Rao GM","Dr.Rohit Sharma GM","Dr.Anil Rao GM",
                    "Dr.Mahesh Sharma GM","Dr.Santosh Rao GM","Dr.Naveen Sharma GM","Dr.Deepak Rao GM","Dr.Girish Sharma GM",
                    "Dr.Hemant Rao GM","Dr.Ramesh Sharma GM","Dr.Karthik Rao GM","Dr.Sharath Sharma GM","Dr.Vinod Rao GM"
                };
                return geriatricDoctors;
            }


            else if (specialization.equals("Critical Care")) {
                String criticalCareDoctors[] = {
                    "Dr.Abhay Rao CC","Dr.Rahul Sharma CC","Dr.Kiran Rao CC","Dr.Vivek Sharma CC","Dr.Nitin Rao CC",
                    "Dr.Sachin Sharma CC","Dr.Manoj Rao CC","Dr.Anil Sharma CC","Dr.Ramesh Rao CC","Dr.Girish Sharma CC",
                    "Dr.Sunil Rao CC","Dr.Karthik Sharma CC","Dr.Sharath Rao CC","Dr.Vinod Sharma CC","Dr.Deepak Rao CC"
                };
                return criticalCareDoctors;
            }


            else if (specialization.equals("Nuclear Medicine")) {
                String nuclearDoctors[] = {
                    "Dr.Amarnath Rao NM","Dr.Kunal Sharma NM","Dr.Rohit Menon NM","Dr.Vivek Rao NM","Dr.Nitin Kumar NM",
                    "Dr.Sachin Rao NM","Dr.Manoj Kumar NM","Dr.Anil Rao NM","Dr.Ramesh Kumar NM","Dr.Girish Rao NM",
                    "Dr.Sunil Kumar NM","Dr.Karthik Rao NM","Dr.Sharan Rao NM","Dr.Vinod Kumar NM","Dr.Deepak Rao NM"
                };
                return nuclearDoctors;
            }

         
            else {
                System.out.println(specialization + " not found here");
            }

            return null;
        }


        public static void getDoctors(String[] doctors) {

            System.out.println("fetching doctors....");
            System.out.println("--------------------------------");

                for (String doctor : doctors) {
                    System.out.println(doctor);
                }
            

            System.out.println("Above are the doctors List");
            System.out.println("--------------------------------");
        }

}