// Employee Management System using Inheritance

class Employee {
String name;
int employeeId;
double salary;

// Constructor
Employee(String name, int employeeId, double salary) {
this.name = name;
this.employeeId = employeeId;
this.salary = salary;
}


void displayDetails() {
System.out.println("Employee Name : " + name);
System.out.println("Employee ID : " + employeeId);
System.out.println("Base Salary : " + salary);
}


double calculateSalary() {
return salary;
}
}


class FullTimeEmployee extends Employee {
double bonus;

// Constructor
FullTimeEmployee(String name, int employeeId, double salary, double bonus) {
super(name, employeeId, salary);
this.bonus = bonus;
}


double calculateSalary() {
return salary + bonus;
}


void displayFullTimeEmployee() {
displayDetails();
System.out.println("Bonus : " + bonus);
System.out.println("Total Salary : " + calculateSalary());
}
}


class PartTimeEmployee extends Employee {
int hoursWorked;
double hourlyRate;

// Constructor
PartTimeEmployee(String name, int employeeId, double salary,
int hoursWorked, double hourlyRate) {
super(name, employeeId, salary);
this.hoursWorked = hoursWorked;
this.hourlyRate = hourlyRate;
}


double calculateSalary() {
return hoursWorked * hourlyRate;
}


void displayPartTimeEmployee() {
displayDetails();
System.out.println("Hours Worked : " + hoursWorked);
System.out.println("Hourly Rate : " + hourlyRate);
System.out.println("Total Pay : " + calculateSalary());
}
}

public class EmployeeManagementSystem {
public static void main(String[] args) {


FullTimeEmployee emp1 =
new FullTimeEmployee("Rahul", 101, 50000, 10000);


PartTimeEmployee emp2 =
new PartTimeEmployee("Ankit", 102, 0, 40, 500);

System.out.println("----- Full Time Employee -----");
emp1.displayFullTimeEmployee();

System.out.println();

System.out.println("----- Part Time Employee -----");
emp2.displayPartTimeEmployee();
}
}