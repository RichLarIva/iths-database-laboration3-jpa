package tech.larssonivarsson.richard.ithsdatabaselaboration3jpa.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "person")
public class Person {

    //region Fields
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String firstName;
    private String lastName;
    private LocalDate dob;
    private Double income;

    @OneToMany(mappedBy = "person", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<Task> tasks = new ArrayList<>();
    //endregion

    //region Constructors
    public Person() {
    }

    public Person(String firstName, String lastName, LocalDate dob, Double income) {
        this.firstName = Objects.requireNonNull(firstName, "firstName cannot be null");
        this.lastName = Objects.requireNonNull(lastName, "lastName cannot be null");
        this.dob = dob;
        this.income = income;
    }
    //endregion

    //region Methods & Getters

    public void addTask(Task task) {
        tasks.add(task);
        task.setPerson(this);
    }

    public Integer getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public LocalDate getDob() {
        return dob;
    }

    public Double getIncome() {
        return income;
    }

    public List<Task> getTasks() {
        return tasks;
    }

    @Override
    public String toString() {
        return "id: " + id + "\n\tFull Name: " + firstName + " " + lastName +"\n\tDate of birth: " + dob + "\n\tIncome: " + income;
    }
    //endregion
}
