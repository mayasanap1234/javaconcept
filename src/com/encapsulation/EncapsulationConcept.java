package com.encapsulation;

public class EncapsulationConcept {
	private int empId;
	private String empName;
	
	
	
	public int getEmpId() {
		return empId;
	}



	public void setEmpId(int empId) {
		this.empId = empId;
	}



	public String getEmpName() {
		return empName;
	}



	public void setEmpName(String empName) {
		this.empName = empName;
	}



	public static void main(String[] args) {
		
		EncapsulationConcept ec = new EncapsulationConcept();
		ec.setEmpId(111);
		ec.setEmpName("maya");
		System.out.println(ec.getEmpName());
		System.out.println(ec.getEmpId());
		
	}

}
