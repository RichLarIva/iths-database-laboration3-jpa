package tech.larssonivarsson.richard.ithsdatabaselaboration3jpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tech.larssonivarsson.richard.ithsdatabaselaboration3jpa.model.Person;

public interface PersonRepository extends JpaRepository<Person, Integer> {
}
