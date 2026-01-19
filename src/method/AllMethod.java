package method;

public class AllMethod {

	public static void main(String[] args) {
		
		
		StaticMethod.firstMethod();        //to call Static method no need of object 
		
		Employee emp = new Employee();
		Employee e = emp.getEmpDetails();
		System.out.println(emp.empId);
		System.out.println(emp.EmpName);
		Student stu = new Student();
		System.out.println(stu.name);
		System.out.println(stu.rollno);
		
		
		InstanceMethod i = new InstanceMethod();  //to call instance method need object
		i.instance();
	}

}
