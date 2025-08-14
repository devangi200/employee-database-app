package Employee.Database.App.services;

import Employee.Database.App.entity.Employee;
import Employee.Database.App.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public Employee addEmployee(Employee employee) {
        return repository.save(employee);
    }

    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    public Optional<Employee> getEmployeeById(Long id) {
        return repository.findById(id);
    }

    public Optional<Employee> updateEmployee(Long id, Employee updatedEmp) {
        return repository.findById(id).map(emp -> {
            emp.setName(updatedEmp.getName());
            emp.setDesignation(updatedEmp.getDesignation());
            emp.setSalary(updatedEmp.getSalary());
            return repository.save(emp);
        });
    }

    public boolean deleteEmployee(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
