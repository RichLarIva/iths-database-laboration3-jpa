package tech.larssonivarsson.richard.ithsdatabaselaboration3jpa.model;

import jakarta.persistence.*;

@Entity
@Table(name = "task")
public class Task {
    //region Fields
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String title;

    @ManyToOne
    @JoinColumn(name = "person_id")
    private Person person;
    //endregion

    //region Constructors
    public Task() {
    }

    public Task(String title) {
        this.title = title;
    }
    //endregion

    //region Getters, Setters, and toString()
    public Integer getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Person getPerson() {
        return person;
    }

    public void setPerson(Person person) {
        this.person = person;
    }

    @Override
    public String toString() {
        return "id: " + id + ", Title: " + title;
    }
    //endregion
}
