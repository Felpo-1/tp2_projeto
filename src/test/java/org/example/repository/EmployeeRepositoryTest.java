package org.example.repository;

import org.example.model.Employee;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.data.history.Revision;
import org.springframework.data.history.Revisions;

import org.springframework.context.annotation.Import;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.annotation.Propagation;
import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@Import(org.example.config.AuditConfig.class)
@Transactional(propagation = Propagation.NOT_SUPPORTED)
public class EmployeeRepositoryTest {

    @Autowired
    private EmployeeRepository repository;

    @Test
    public void testHistoryTracking() {
        // 1. Create
        Employee employee = new Employee("Ana Silva", "IT", "Developer");
        employee = repository.saveAndFlush(employee);
        Long id = employee.getId();

        // 2. Modify
        employee.setPosition("Senior Developer");
        repository.saveAndFlush(employee);

        // 3. Delete
        repository.delete(employee);
        repository.flush();

        // Verify history (3 revisions)
        Revisions<Integer, Employee> revisions = repository.findRevisions(id);
        assertThat(revisions.getContent()).hasSize(3);

        Revision<Integer, Employee> rev1 = revisions.getContent().get(0);
        assertThat(rev1.getEntity().getPosition()).isEqualTo("Developer");

        Revision<Integer, Employee> rev2 = revisions.getContent().get(1);
        assertThat(rev2.getEntity().getPosition()).isEqualTo("Senior Developer");
    }

    @Test
    public void testCrudOperations() {
        // Create
        Employee employee = new Employee("Carlos Dias", "HR", "Manager");
        employee = repository.save(employee);
        assertThat(employee.getId()).isNotNull();

        // Read
        Employee found = repository.findById(employee.getId()).orElse(null);
        assertThat(found).isNotNull();
        assertThat(found.getName()).isEqualTo("Carlos Dias");

        // Update
        found.setPosition("Director");
        repository.save(found);
        Employee updated = repository.findById(employee.getId()).orElse(null);
        assertThat(updated.getPosition()).isEqualTo("Director");

        // Delete
        repository.delete(updated);
        assertThat(repository.findById(employee.getId())).isEmpty();
    }
}
