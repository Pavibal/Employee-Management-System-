package com.techietact.emsservice;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

import com.techietact.emsbo.EmployeeBo;


public class EmployeeServiceImpl implements EmployeeService{
	
	ArrayList<EmployeeBo> list=new ArrayList<>();
    //static EmployeeServiceImpl emp=new EmployeeServiceImpl();
	private static int id=1;
	@Override
	public void Create() {
		Scanner sc=new Scanner(System.in);
		EmployeeBo info=new EmployeeBo();
		
		info.setEmployeeId(id++);
	
		
		boolean con2=true;
		System.out.println("Enter the user Name : ");
		try {
		
		while(con2) {
			String name=sc.nextLine();
			Character fr=name.charAt(0);
			if(!name.isEmpty()&&Character.isUpperCase(fr)) {
			info.setEmployeeName(name);
			con2=false;
		}else {
			System.out.println("First letter should be capital");
		}	
		}}catch(Exception e){
			System.out.println(e);
			e.printStackTrace();
		}
		
		boolean con3=true;
		System.out.println("Enter the Employee Email Id: ");
		try {
		while(con3) {
			String email=sc.nextLine();
			
			if(!email.isEmpty() && email.contains("@gmail.com")) {
				
			info.setEmployeeEmailId(email.toLowerCase());
			
			con3=false;
		}
			else {
				System.out.println("Please enter valid mail id");
			}
			
		}}catch(Exception e){
			System.out.println(e);
			e.printStackTrace();
		}
		
		boolean con4=true;
		System.out.println("Enter the Employeee Password : ");
		try {
		while(con4) {
			String password=sc.nextLine();
			if(!password.isEmpty()) {	
			info.setEmployeePassword(password);
			con4=false;
		}
			else {
				System.out.println("Please enter the password");
			}
			
		}}catch(Exception e){
			System.out.println(e);
			e.printStackTrace();
		}
		
		boolean con5=true;
		System.out.println("Enter the Employee Mobile Number : ");
		try {
			
		while(con5) {
			String mobileNo=sc.nextLine();
			//if(mobileNo.length()==10 && mobileNo.matches("\\d{10}")) {
			if(mobileNo.length()==10 && mobileNo.matches("\\d+")) {
			info.setEmployeeMobileNum(mobileNo);
			con5=false;
		}else {
			System.out.println("Enter only 10 digit mobile number!");
		}
			
		}}catch(Exception e){
			System.out.println(e);
			e.printStackTrace();
		}
		
		boolean con6=true;
		System.out.println("Enter the Employee Aadhar Number : ");
		try {
			sc.nextLine();
		while(con6) {
			String aadharNo=sc.nextLine();
			if(aadharNo.length()==12 && aadharNo.matches("\\d{12}")) {
			//if(aadharNo.length()==14 && aadharNo.matches("\\d+")) {
			info.setEmployeeAadharNum(aadharNo);
			con6=false;
		}else {
			System.out.println("Please enter 12 digit Aadhar number");
		}	
		}}catch(Exception e){
			System.out.println(e);
			e.printStackTrace();
		}
		
		boolean con7=true;
		System.out.println("Enter the Employee DOB in (dd/MM/yyyy) formate: ");
		try {
		    while (con7) {
		        String dobIn = sc.nextLine();

		        if (!dobIn.isEmpty()) {
		            SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");
		            format.setLenient(false); 

		            try {
		                Date dobDate = format.parse(dobIn);
		                String formattedDOB = format.format(dobDate);

		                info.setEmployeeDOB(formattedDOB); 
		                con7 = false;
		            } catch (ParseException pe) {
		                System.out.println("Invalid date format");
		                System.out.println("Please re-enter the DOB");
		            }
		        }
		    }
		} catch (Exception e) {
		    System.out.println(e);
		    e.printStackTrace();
		}

		
		System.out.println("Enter the user City : ");
		boolean con8=true;
		try {
		
		while(con8) {
			String city=sc.nextLine();
			if(!city.isEmpty()) {
			info.setEmployeeCity(city);
			con8=false;
		}	
		}}catch(Exception e){
			System.out.println(e);
			e.printStackTrace();
		}
		
		System.out.println("Enter the Employee State : ");
		boolean con9=true;
		try {
		
		while(con9) {
			String state=sc.nextLine();
			if(!state.isEmpty()) {
			info.setEmployeeState(state);
			con9=false;
		}	
		}}catch(Exception e){
			System.out.println(e);
			e.printStackTrace();
		}
		
		System.out.println("Enter the Employee Country : ");
		boolean con10=true;
		try {
		
		while(con10) {
			String country=sc.nextLine();
			if(!country.isEmpty()) {
			info.setEmployeeCountry(country);
			con10=false;
		}	
		}}catch(Exception e){
			System.out.println(e);
			e.printStackTrace();
		}
		list.add(info);
		System.out.println("Employee details are created successfully");
		System.out.println("**************************************************");
	}
	
	
	@Override
	public void List() {
		if(!list.isEmpty()) {
			for(EmployeeBo lis:list) {
				System.out.println("The Employee Id        : "+lis.getEmployeeId());
				System.out.println("The Employee Name      : "+lis.getEmployeeName());
				System.out.println("The Employee Email Id  : "+lis.getEmployeeEmailId());
				System.out.println("The Employee Password  : "+lis.getEmployeePassword());
				System.out.println("The Employee Mobile No : "+lis.getEmployeeMobileNum());
				System.out.println("The Employee Aadhar No : "+lis.getEmployeeAadharNum());
				System.out.println("The Employee DOB       : "+lis.getEmployeeDOB());
				System.out.println("The Employee City      : "+lis.getEmployeeCity());
				System.out.println("The Employee State     : "+lis.getEmployeeState());
				System.out.println("The Employee Country   : "+lis.getEmployeeCountry());
				System.out.println("****************************************************");
				System.out.println("Employee List are shown successfully");
			
			}	
		}else {
			System.out.println("No list found!");
		}
	}

	@Override
	public void View() {
		Scanner sc=new Scanner(System.in);
	if(!list.isEmpty()) {
		System.out.println("Enter the Employee Id for view : ");
		int vieId=sc.nextInt();
		for(EmployeeBo vie:list) {
			if(vie.getEmployeeId()==vieId) {
				System.out.println("The Employee Id        : "+vie.getEmployeeId());
				System.out.println("The Employee Name      : "+vie.getEmployeeName());
				System.out.println("The Employee Email Id  : "+vie.getEmployeeEmailId());
				System.out.println("The Employee Password  : "+vie.getEmployeePassword());
				System.out.println("The Employee Mobile No : "+vie.getEmployeeMobileNum());
				System.out.println("The Employee Aadhar No : "+vie.getEmployeeAadharNum());
				System.out.println("The Employee DOB       : "+vie.getEmployeeDOB());
				System.out.println("The Employee City      : "+vie.getEmployeeCity());
				System.out.println("The Employee State     : "+vie.getEmployeeState());
				System.out.println("The Employee Country   : "+vie.getEmployeeCountry());
				System.out.println("****************************************************");
				System.out.println("Employee detail are shown successfully");
		}
		
	}}else {
		System.out.println("No details is available");
	}
		
	}

	@Override
	public void Update() {
		
		Scanner scan=new Scanner(System.in);
		if(!list.isEmpty()) {
			System.out.println("Enter the Employee Id for update : ");
			int upId=scan.nextInt();
			scan.nextLine();
			for(EmployeeBo up:list) {
				if(up.getEmployeeId()==upId) {
					
					boolean con2=true;
					System.out.println("Enter the user Name : ");
					try {
					
					while(con2) {
						String name=scan.nextLine();
						Character fr=name.charAt(0);
						if(!name.isEmpty()&&Character.isUpperCase(fr)) {
					    up.setEmployeeName(name);
						con2=false;
					}else {
						System.out.println("First letter should be capital");
					}	
					}}catch(Exception e){
						System.out.println(e);
						e.printStackTrace();
					}
					
					boolean con3=true;
					System.out.println("Enter the Employee Email Id: ");
					try {
					while(con3) {
						String email=scan.nextLine();
						
						if(!email.isEmpty() && email.contains("@gmail.com")) {
							
						up.setEmployeeEmailId(email.toLowerCase());
						
						con3=false;
					}
						else {
							System.out.println("Please enter valid mail id");
						}
						
					}}catch(Exception e){
						System.out.println(e);
						e.printStackTrace();
					}
					
					boolean con4=true;
					System.out.println("Enter the Employeee Password : ");
					try {
					while(con4) {
						String password=scan.nextLine();
						if(!password.isEmpty()) {	
						up.setEmployeePassword(password);
						con4=false;
					}
						else {
							System.out.println("Please enter the password");
						}
						
					}}catch(Exception e){
						System.out.println(e);
						e.printStackTrace();
					}
					
					boolean con5=true;
					System.out.println("Enter the Employee Mobile Number : ");
					try {
					while(con5) {
						String mobileNo=scan.nextLine();
						//if(mobileNo.length()==10 && mobileNo.matches("\\d{10}")) {
						if(mobileNo.length()==10 && mobileNo.matches("\\d+")) {
						up.setEmployeeMobileNum(mobileNo);
						con5=false;
					}else {
						System.out.println("Enter only 10 digit mobile number!");
					}
						
					}}catch(Exception e){
						System.out.println(e);
						e.printStackTrace();
					}
					
					boolean con6=true;
					System.out.println("Enter the Employee Aadhar Number : ");
					try {
					while(con6) {
						String aadharNo=scan.nextLine();
						//if(aadharNo.length()==10 && aadharNo.matches("\\d{12}")) {
						if(aadharNo.length()==12 && aadharNo.matches("\\d+")) {
						up.setEmployeeAadharNum(aadharNo);
						con6=false;
					}else {
						System.out.println("Please enter 12 digit Aadhar number");
					}	
					}}catch(Exception e){
						System.out.println(e);
						e.printStackTrace();
					}
					
					boolean con7=true;
					System.out.println("Enter the Employee DOB in (dd/MM/yyyy) formate: ");
					try {
					    while (con7) {
					        String dobIn = scan.nextLine();

					        if (!dobIn.isEmpty()) {
					            SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");
					            format.setLenient(false); 

					            try {
					                Date dobDate = format.parse(dobIn);
					                String formattedDOB = format.format(dobDate);

					                up.setEmployeeDOB(formattedDOB); 
					                con7 = false;
					            } catch (ParseException pe) {
					                System.out.println("Invalid date format");
					                System.out.println("Please re-enter the DOB");
					            }
					        }
					    }
					} catch (Exception e) {
					    System.out.println(e);
					    e.printStackTrace();
					}
					
					System.out.println("Enter the user City : ");
					boolean con8=true;
					try {
					
					while(con8) {
						String city=scan.nextLine();
						if(!city.isEmpty()) {
						up.setEmployeeCity(city);
						con8=false;
					}	
					}}catch(Exception e){
						System.out.println(e);
						e.printStackTrace();
					}
					
					System.out.println("Enter the Employee State : ");
					boolean con9=true;
					try {
					
					while(con9) {
						String state=scan.nextLine();
						if(!state.isEmpty()) {
						up.setEmployeeState(state);
						con9=false;
					}	
					}}catch(Exception e){
						System.out.println(e);
						e.printStackTrace();
					}
					
					System.out.println("Enter the Employee Country : ");
					boolean con10=true;
					try {
					
					while(con10) {
						String country=scan.nextLine();
						if(!country.isEmpty()) {
						up.setEmployeeCountry(country);
						con10=false;
					}	
					}}catch(Exception e){
						System.out.println(e);
						e.printStackTrace();
					}
				    
					System.out.println("****************************************************");
					System.out.println("Employee detail are updated successfully");
			}else {
				System.out.println("Please enter valid id ");
				break;
			}
			
	
			}}else {
			System.out.println("No details is available");
		}
		
	}

	@Override
	public void Delete() {
		Scanner scan=new Scanner(System.in);
		if(!list.isEmpty()) {
			System.out.println("Enter the Employee Id for delete : ");
			int del=scan.nextInt();
			scan.nextLine();
			    for(int i=0;i<list.size();i++) {
				if(list.get(i).getEmployeeId()==del) {
					list.remove(i);
					System.out.println("Successfully deleted");
				}
					
				}
			}else {
		System.out.println("No data found!");
	}

	}


	@Override
	public void SearchBymailId() {
		Scanner sc=new Scanner(System.in);
		if(!list.isEmpty()) {
			System.out.println("Enter the Maid Id & Password for search :");
			System.out.println("Enter the MailId :");
			String mailSer=sc.nextLine();
		    System.out.println("Enter the Password :");
			String passSer=sc.nextLine();
			for(EmployeeBo Ser:list) {
				if(Ser.getEmployeeEmailId().equals(mailSer) && Ser.getEmployeePassword().contains(passSer)) {
					System.out.println("The Employee Id        : "+Ser.getEmployeeId());
					System.out.println("The Employee Name      : "+Ser.getEmployeeName());
					System.out.println("The Employee Email Id  : "+Ser.getEmployeeEmailId());
					System.out.println("The Employee Password  : "+Ser.getEmployeePassword());
					System.out.println("The Employee Mobile No : "+Ser.getEmployeeMobileNum());
					System.out.println("The Employee Aadhar No : "+Ser.getEmployeeAadharNum());
					System.out.println("The Employee DOB       : "+Ser.getEmployeeDOB());
					System.out.println("The Employee City      : "+Ser.getEmployeeCity());
					System.out.println("The Employee State     : "+Ser.getEmployeeState());
					System.out.println("The Employee Country   : "+Ser.getEmployeeCountry());
			}
			
		}}else {
			System.out.println("No data is found!");
		}
		
		
	}


	@Override
	public void Exit() {
		System.out.println("Thank you for spending the valid time");
		
	}
}
