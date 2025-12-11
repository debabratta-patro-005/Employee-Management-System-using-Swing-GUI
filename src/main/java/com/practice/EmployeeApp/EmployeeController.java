package com.practice.EmployeeApp;

import java.util.List;

// Spring Web controller removed. This class provides simple programmatic access
// to EmployeeManagement methods for non-web usage (original controller behavior
// relied on Spring MVC annotations which have been removed).
public class EmployeeController {

    private final EmployeeManagement dao = new EmployeeManagement();

    public List<Employee> all() {
        return dao.getAllEmployees();
    }

    public Employee get(int id) {
        return dao.getEmployeeByIdObject(id);
    }

    public boolean create(Employee emp) {
        return dao.addEmployee(emp);
    }

    public boolean update(int id, Employee emp) {
        boolean nameUpdated = true;
        if (emp.getName() != null) nameUpdated = dao.updateEmployeeField(id, "name", emp.getName());
        boolean emailUpdated = true;
        if (emp.getEmail() != null) emailUpdated = dao.updateEmployeeField(id, "email", emp.getEmail());
        boolean phoneUpdated = true;
        if (emp.getPhone() != null) phoneUpdated = dao.updateEmployeeField(id, "phone", emp.getPhone());
        return nameUpdated && emailUpdated && phoneUpdated;
    }

    public boolean delete(int id) {
        return dao.deleteEmployeeById(id);
    }
}