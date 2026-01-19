package method;

public class MethodCallByObject {
	

	public static void main(String[] args) {
		Student maya = new Student();
		//maya.getStudent(22);
		
		Student s = maya .getStudent(22);
		System.out.println(s.name);
		Employee emp = new Employee();
		Employee e = emp.getEmpDetails();
		System.out.println(e.EmpName);
		System.out.println(e.Salary );


	}

}
