package in.sp.main;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import in.sp.main.entities.Student;
import in.sp.main.services.StudentService;
import in.sp.main.services.StudentServiceImpl;

@SpringBootApplication
public class SpringbootWithDataJpa1Application {

	public static void main(String[] args) {
		ApplicationContext context=SpringApplication.run(SpringbootWithDataJpa1Application.class, args);

		StudentService stdService= context.getBean(StudentServiceImpl.class);
//---------------insert------------------------------
//		Student std =new Student();
//		
//		std.setName("amit");
//		std.setRollno(102);
//		std.setMarks(96.2f);
//		boolean status =stdService.addStudentDetails(std);
//		if(status=true) {
//			
//			System.out.println("std object inserted succesfully...");
//		}
//		else {
//			System.out.println("Student std not inserted due to some error..");
//		}

//----------------------select operation1---------------------
//		
//		List<Student> stdList = stdService.getAllStdDetails();
//		for(Student std : stdList) {
//
//		System.out.println("Id : "+std.getId());
//		System.out.println("Name : "+std.getName());
//		System.out.println("Rollno: "+std.getRollno());
//		System.out.println("Marks : "+std.getMarks());
//		System.out.println("----------------");
//
//		}
		
		//----------------------select operation2---------------------	
//		Student std = stdService.getStdDetails(1L);
//		if(std!=null) {
//		System.out.println("Id: "+std.getId());
//		System.out.println("Name:"+std.getName());
//		System.out.println("Rollno: "+std.getRollno());
//		System.out.println("Marks: "+std.getMarks());
//		}
//		else {
//			System.out.println("student not found");
//		}
		
		// ---------- update operation3--------------------
//		boolean status = stdService.updateStdDetails(1L, 91.7f);
//		if(status)
//
//		System.out.println("Student details updated successfully");
//
//		else
//		{
//			System.out.println("Student details not updated due to some error");
//		}

		// ---------- update operation4--------------------

		boolean status = stdService.deleteStdDetails(1L);
		

		if(status)
		{
			System.out.println("Student details deleted successfully");
		}
		else {
		System.out.println("Student details not deleted due to some error");
		}
		
	}

}
