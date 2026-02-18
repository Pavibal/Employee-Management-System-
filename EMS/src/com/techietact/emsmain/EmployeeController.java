package com.techietact.emsmain;

import java.util.Scanner;

import com.techietact.emsservice.EmployeeService;
import com.techietact.emsservice.EmployeeServiceImpl;

public class EmployeeController {

	public static void main(String[] args) {
		
		EmployeeService ems=new EmployeeServiceImpl();
		Scanner sc=new Scanner(System.in);
		intro();
		
       boolean ComOpen=true;
		
		while(ComOpen) {
			System.out.println("   ******************************");
			System.out.println("Please enter the menu is shown below");
			System.out.println("   ******************************");
			System.out.println("1. |CREATE THE EMPLOYEE DETAILS |");
			System.out.println("2. |LIST THE EMPLOYEE DETAILS   |");
			System.out.println("3. |VIEW THE EMPLOYEE DETAILS   |");
			System.out.println("4. |UPDATE THE EMPLOYEE DETAILS |");
			System.out.println("5. |DELETE THE EMPLOYEE DETAILS |");
			System.out.println("6. |SEARCH BY EMPLOYEE MAIL ID  |");
			System.out.println("7. |Exit                        |");
			System.out.println("   ******************************");
			int menu=sc.nextInt();
			
			switch(menu) {
			case 1:
				ems.Create();
				break;
			case 2:
				ems.List();
				break;
			case 3:
				ems.View();
				break;
			case 4:
				ems.Update();
				break;
			case 5:
				ems.Delete();
				break;
			case 6:
				ems.SearchBymailId();
				break;
			case 7:
				ems.Exit();
				ComOpen=false;
				break;
				default :
					System.out.println("Please enter the valid menu!");
			}
	}
	}
	
	public static void intro() {
		System.out.println("|----------------------------------------------|");
		System.out.println("|Welcome to the Employee Management System(EMS)|");
		System.out.println("|----------------------------------------------|");
	}

}
