package in.scalive.empmgmt.app;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import in.scalive.empmgmt.dao.EmpDAO;
import in.scalive.empmgmt.dbutil.DBConnection;
import in.scalive.empmgmt.pojo.EmpPojo;

public class EmpMgmtApp {
	private static Scanner kb=new Scanner(System.in);
	public static void main(String[] args) {
		
		int choice;
		do {
			System.out.println("Select an operation");
			System.out.println("1.Add Emp\n2.Search by id\n3.View All\n4.Update\n5.Delete\n6.Exit");
			choice=kb.nextInt();
			switch(choice) {
			case 1:
						addEmp();
						break;
			case 2:
						searchEmp();
						break;
			case 3:
						viewAll();
						break;
			case 4:
						updateEmp();
						break;
			case 5:
						deleteEmp();
						break;
			case 6:
						DBConnection.closeConnection();
						System.out.println("Thank you. Have a nice day");
						break;
			default:
						System.out.println("Invalid Choice. Try Again");
						
			}
		}while(choice!=6);
		
	}
	private static void deleteEmp() {
		System.out.println("Enter empid");
		int id=kb.nextInt();
		boolean res=false;
		try {
			res=EmpDAO.deleteEmp(id);
		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			System.out.println("Error in deleting the rec:"+e1.getMessage());
			
		}
		if(res==true) {
			System.out.println("Rec deleted");
		}else {
			System.out.println("Rec not deleted");
		}
		
	}
	private static void updateEmp() {
		// TODO Auto-generated method stub
		System.out.println("Enter employee number:");
	    int eno = kb.nextInt();

	    kb.nextLine(); // buffer clear

	    System.out.println("Enter employee name:");
	    String name = kb.nextLine();

	    System.out.println("Enter salary:");
	    double sal = kb.nextDouble();

	    System.out.println("Enter department number:");
	    int deptno = kb.nextInt();

	    EmpPojo e = new EmpPojo();

	    e.setEname(name);
	    e.setSal(sal);
	    e.setDeptno(deptno);

	    boolean res = false;

	    try {

	        res = EmpDAO.updateEmp(eno, e);

	    } catch (SQLException e1) {

	        System.out.println("Error in updating record: " + e1.getMessage());
	    }

	    if (res) {
	        System.out.println("Record updated successfully");
	    } else {
	        System.out.println("Record not updated");
	    }
		
	}
	private static void viewAll() {
		try {
			List<EmpPojo>empList=EmpDAO.getAllEmp();
			if(empList.isEmpty()) {
				System.out.println("No emp in the DB");
			}else {
				System.out.println("Total emp:"+empList.size());
				for(EmpPojo e:empList) {
					System.out.println(e);
				}
			}
		}catch (SQLException e1) {
			// TODO Auto-generated catch block
			System.out.println("Error in dispplaying all rec:"+e1.getMessage());
			
		}
		
	}
	private static void addEmp() {
		System.out.println("Enter empid");
		int id=kb.nextInt();
		
		System.out.println("Enter name");
		String name=kb.next();
		
		System.out.println("Enter salary");
		double sal=kb.nextDouble();
		
		System.out.println("Enter deptno");
		int dno=kb.nextInt();
		
		EmpPojo e=new EmpPojo();
		e.setEname(name);
		e.setEmpno(id);
		e.setSal(sal);
		e.setDeptno(dno);
		boolean res=false;
		try {
			res=EmpDAO.addEmp(e);
		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			System.out.println("Error in inserting the rec:"+e1.getMessage());
			
		}
		if(res==true) {
			System.out.println("Rec inserted");
		}else {
			System.out.println("Rec not inserted");
		}
				
		
		
		
	}
	private static void searchEmp() {
		System.out.println("Enter empid");
		int id=kb.nextInt();
		try {
			EmpPojo e=EmpDAO.searchById(id);
			if(e!=null) {
				System.out.println(e);
			}else {
				System.out.println("Record not found");
				
			}
		}catch (SQLException e1) {
			// TODO Auto-generated catch block
			System.out.println("Error in searching the rec:"+e1.getMessage());
			
		}
	}
	
}
