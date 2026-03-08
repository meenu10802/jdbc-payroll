package org.payroll;

public class Main {

    public static void main(String[] args) {

        EmployeeDAO dao = new EmployeeDAO();

        dao.insertEmployee("Kaviya", 50000);
        dao.insertEmployee("Rahul", 60000);

        dao.getEmployees();

        dao.updateSalary(1, 70000);

        dao.deleteEmployee(2);

        dao.getEmployees();
    }
}