package org.example.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.hibernate.envers.Audited;

@Entity
@Audited
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name cannot be empty")
    @Size(min = 2, max = 100, message = "Name must have between 2 and 100 characters")
    private String name;

    @NotBlank(message = "Department cannot be empty")
    @Size(min = 2, max = 100, message = "Department must have between 2 and 100 characters")
    private String department;

    @NotBlank(message = "Position cannot be empty")
    @Size(min = 2, max = 50, message = "Position must have between 2 and 50 characters")
    private String position;

    public Employee() {}
    
    public Employee(String name, String department, String position) {
        this.name = name;
        this.department = department;
        this.position = position;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
}
