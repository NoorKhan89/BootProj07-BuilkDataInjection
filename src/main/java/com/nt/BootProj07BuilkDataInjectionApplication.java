package com.nt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.nt.sbeans.Department;
import com.nt.sbeans.Employee;

@SpringBootApplication
public class BootProj07BuilkDataInjectionApplication {

	public static void main(String[] args) {
		// get Access to IOC Container
	ApplicationContext ctx = SpringApplication.run(BootProj07BuilkDataInjectionApplication.class, args);
	
	// get the Spring bean class object 
	Employee emp=ctx.getBean("emp",Employee.class);
	System.out.println("Emp deta:: "+emp);
	Department dept = ctx.getBean("dept",Department.class);
	System.out.println("department Data ::"+dept);
	
	
	
	}

}
