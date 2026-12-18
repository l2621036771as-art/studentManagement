package raisetech.studentManagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.HashMap;
import org.springframework.web.bind.annotation.RequestParam;

@SpringBootApplication
@RestController

public class StudentManagementApplication {

	private Map<String, Integer> students = new HashMap<>();
    public static void main(String[] args) {
        SpringApplication.run(StudentManagementApplication.class, args);
    }

	@GetMapping("/students")
	public Map<String, Integer> getStudents() {
		return students;
	}

	@PostMapping("/students")
	public void setStudent(@RequestParam("name") String name,
						   @RequestParam("age") int age) {
		students.put(name, age);
	}
}
