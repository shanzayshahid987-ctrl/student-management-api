package student_.api;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;

//Entity tells database to make table from this class
@Entity
public class Student {

    // ID marks the primary key in table
    @Id
    @NotBlank
    @Pattern(regexp = "^\\d{2}-\\d{6,8}-\\d{3}$", message = "Enrollment must look like 00-000000-000")
    private String enrollmentNumber;

    @NotBlank
    private String name;

    @NotBlank
    private String fatherName;

    @NotNull
    @Past
    private LocalDate dob;

    @Email
    @NotBlank
    private String email;

    @NotNull
    @DecimalMin("0.0")
    @DecimalMax("4.0")
    private Double cgpa;

    @NotBlank
    private String department;

    @NotBlank
    private String section;

    public String getEnrollmentNumber() {
        return enrollmentNumber;
    }

    public void setEnrollmentNumber(String enrollmentNumber) {
        this.enrollmentNumber = enrollmentNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Double getCgpa() {
        return cgpa;
    }

    public void setCgpa(Double cgpa) {
        this.cgpa = cgpa;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getSection() {
        return section;
    }

    public void setSection(String section) {
        this.section = section;
    }

    public String getFatherName() {
        return fatherName;
    }

    public void setFatherName(String fatherName) {
        this.fatherName = fatherName;
    }

}