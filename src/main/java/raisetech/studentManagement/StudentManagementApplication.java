package raisetech.studentManagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@SpringBootApplication
@RestController
public class StudentManagementApplication {

	@Autowired
	private StudentRepository repository;

	public static void main(String[] args) {
		SpringApplication.run(StudentManagementApplication.class, args);
	}

	@GetMapping("/student")
	public Student getStudent(@RequestParam("name") String name) {
		return repository.searchByName(name);
	}

	@PostMapping("/student")
	public void registerStudent(@RequestParam("name") String name,
								@RequestParam("age") int age) {
		repository.registerStudent(name, age);
	}

	@PatchMapping("/student")
	public void updateStudent(@RequestParam("name") String name,
							  @RequestParam("age") int age) {
		repository.updateStudent(name, age);
	}

	@DeleteMapping("/student")
	public void deleteStudent(@RequestParam("name") String name) {
		repository.deleteStudent(name);
	}

	@GetMapping("/students")
	public List<Student> getStudents() {
		return repository.searchAll();
	}
}