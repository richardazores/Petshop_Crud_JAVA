package jay.springbootcrudpetshop.repository;

import jakarta.persistence.Id;
import jay.springbootcrudpetshop.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
