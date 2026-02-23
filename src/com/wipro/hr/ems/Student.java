package com.wipro.hr.ems;

import java.io.Serializable;

import com.wipro.hr.ems.exception.EMSexception;

//instance variables
public class Student implements Serializable{
	
	static{
		//first thing which gets executed and is only exectued once throughout
		// static block
		//load external libs like jdbc drivers
		System.out.println("static block 1");
	}
	
	
	@Override
	public String toString() {
		return "student [rollno=" + rollno + ", name=" + name + ", sal=" + sal
				+ "]";
	}
	private int rollno;
	 private String name;//setting both properties to private to avoid misuse of the class
	 private transient double sal=20000;
	 private static int objCount;
	 
	 //2 argument constructor
	 public Student(int rollno,String name) throws EMSexception{//no return type and same name as the class
		 objCount++;
		 //this.rollno=rollno;
		 this.setrollno(rollno);
		 this.setname(name);
	 }
	 public static int getobjCount(){
			return objCount;//only get use madtidivi not set cause it can be manipulated and we are manually setting it without any parameters.
		}
public void setrollno(int prollno) throws EMSexception{//setter to set rollno
	if(prollno<=0){
		throw new EMSexception("invalid roll no"+ rollno);
		//System.out.println("invalid roll no");//here local variable and instance variable have different names so nediyutte
		//return;
	}
	rollno=prollno;
	
}
//mutator
public void setname(String name) throws EMSexception{//local variable
	if(name.trim().equals("")){
        throw new EMSexception("name cannot be empty");
	}
	this.name=name;
}
public String getname(){//accessor
	return name;
}
public int getrollno(){//getter to get name
	return rollno;
}
static{
	System.out.println("static block 2");
}
}