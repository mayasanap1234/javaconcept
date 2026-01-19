package com.encapsulation;

public class ParentEncapsulation {
	
	private int rolllno;
	private String name;
	
	public int getRolllno() {
		return rolllno;
	}

	public void setRolllno(int rolllno) {
		if(rolllno<1 || rolllno>100) {
			System.out.println("invalid rollno");
		}else {
			this.rolllno = rolllno;

		}
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

 	public static void main(String[] args) {

		ParentEncapsulation p = new ParentEncapsulation();
		p.setName("maya");
		System.out.println(p.getName());
		
		p.setRolllno(101);
		 System.out.println(p.getRolllno());
	}

}
