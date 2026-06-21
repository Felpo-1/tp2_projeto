package org.example.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.history.Revision;
import org.springframework.stereotype.Service;
import org.example.model.Employee;
import org.example.repository.EmployeeRepository;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public List<Employee> listEmployees() {
        return repository.findAll();
    }

    public Employee hire(Employee employee) {
        return repository.save(employee);
    }
    
    public Employee findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Employee not found"));
    }

    public Employee update(Long id, Employee employeeDetails) {
        Employee employee = findById(id);
        employee.setName(employeeDetails.getName());
        employee.setDepartment(employeeDetails.getDepartment());
        employee.setPosition(employeeDetails.getPosition());
        return repository.save(employee);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public List<Employee> getHistory(Long id) {
        return repository.findRevisions(id).getContent().stream()
                .map(Revision::getEntity)
                .collect(Collectors.toList());
    }
}
