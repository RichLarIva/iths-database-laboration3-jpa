package tech.larssonivarsson.richard.ithsdatabaselaboration3jpa;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import tech.larssonivarsson.richard.ithsdatabaselaboration3jpa.model.Person;
import tech.larssonivarsson.richard.ithsdatabaselaboration3jpa.model.Task;
import tech.larssonivarsson.richard.ithsdatabaselaboration3jpa.repository.PersonRepository;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class Main implements CommandLineRunner {

    private static final String MENU = """
            ~~~~ Menu ~~~~
            1. Create a new person
            2. Show all people
            3. Add a task to a person
            4. Show a person and their tasks
            5. Delete a person
            6. (q) Quit""";

    private final PersonRepository personRepository;

    public Main(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        boolean running = true;

        while (running) {
            IO.println(MENU);
            String choice = IO.readln("Choice: ");
            // Normalizes that way if empty string it won't return as null and crash the program!
            String normalizedChoice = (choice == null) ? "" : choice.trim().toLowerCase();


            switch (normalizedChoice) {
                case "1":
                    createPerson();
                    break;
                case "2":
                    showAllPeople();
                    break;
                case "3":
                    addTaskToPerson();
                    break;
                case "4":
                    showPersonWithTasks();
                    break;
                case "5":
                    deletePerson();
                    break;
                case "q":
                case "6":
                    running = false;
                    IO.println("Quitting application...");
                    break;
                default:
                    IO.println("Invalid option...\nTry again.");
                    break;
            }
        }
    }

    //region Menu Actions
    private void createPerson() {
        String firstName = readRequiredString("First name: ");
        String lastName = readRequiredString("Last name: ");
        LocalDate dob = readLocalDate("Date of birth (YYYY-MM-DD): ");
        Double income = readDouble("Income: ");

        Person person = new Person(firstName, lastName, dob, income);
        personRepository.save(person);
        IO.println("Person saved!");
    }

    private void showAllPeople() {
        List<Person> people = personRepository.findAll();
        if (people.isEmpty()) {
            IO.println("No people found.");
            return;
        }
        for (Person person : people) {
            IO.println(person);
        }
    }

    private void addTaskToPerson() {
        Integer id = readInt("Enter person ID: ");
        Optional<Person> optionalPerson = personRepository.findById(id);

        if (optionalPerson.isEmpty()) {
            IO.println("No person found with ID: " + id);
            return;
        }

        String title = readRequiredString("Task title: ");
        Person person = optionalPerson.get();
        person.addTask(new Task(title));
        personRepository.save(person);
        IO.println("Task added and saved!");
    }

    private void showPersonWithTasks() {
        Integer id = readInt("Enter person ID: ");
        Optional<Person> optionalPerson = personRepository.findById(id);

        if (optionalPerson.isEmpty()) {
            IO.println("No person found with ID: " + id);
            return;
        }

        Person person = optionalPerson.get();
        IO.println(person);

        List<Task> tasks = person.getTasks();
        if (tasks.isEmpty()) {
            IO.println("This person has no tasks.");
            return;
        }

        IO.println("Tasks:");
        for (Task task : tasks) {
            IO.println(" - " + task);
        }
    }

    private void deletePerson() {
        Integer id = readInt("Enter person ID to delete: ");
        Optional<Person> optionalPerson = personRepository.findById(id);

        if (optionalPerson.isEmpty()) {
            IO.println("No person found with ID: " + id);
            return;
        }

        personRepository.delete(optionalPerson.get());
        IO.println("Person and their tasks have been deleted.");
    }
    //endregion

    //region Input Helpers
    private String readRequiredString(String prompt) {
        while (true) {
            String input = IO.readln(prompt);
            if (input != null && !input.isBlank()) {
                return input.trim();
            }
            IO.println("Field cannot be empty. Try again.");
        }
    }

    private Integer readInt(String prompt) {
        while (true) {
            String input = IO.readln(prompt);
            if (input != null) {
                try {
                    return Integer.parseInt(input.trim());
                }
                catch (NumberFormatException ignored) {
                }
            }
            IO.println("Invalid ID. Enter a whole number.");
        }
    }

    private LocalDate readLocalDate(String prompt) {
        while (true) {
            String input = IO.readln(prompt);
            if (input != null) {
                try {
                    return LocalDate.parse(input.trim());
                }
                catch (DateTimeParseException ignored) {
                }
            }
            IO.println("Invalid date format. Use YYYY-MM-DD.");
        }
    }

    private Double readDouble(String prompt) {
        while (true) {
            String input = IO.readln(prompt);
            if (input != null) {
                try {
                    double value = Double.parseDouble(input.trim());
                    if (!Double.isNaN(value) && !Double.isInfinite(value)) {
                        return value;
                    }
                }
                catch (NumberFormatException ignored) {
                }
            }
            IO.println("Invalid number. Try again.");
        }
    }
    //endregion
}
