package main.java.com.example.midtern.controller;
import com.example.demo.dto.StudentDto;
import com.example.demo.entity.Student;
import com.example.demo.mapper.StudentMapper;
import main.java.com.example.demo.repository.StudentRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final StudentRepository repository;
    private final StudentMapper mapper;
    public StudentController(StudentRepository repository, StudentMapper mapper){
        this.repository = repository;
        this.mapper = mapper;
    }
    @GetMapping
    public list<StudentDto> getAll() {
        return repository.findAll().stream().map(mapper::to.Dto).toList();
    }
    @PostMapping
    public Student create(@RequestBody Student student){
        return repository.save(student);
    }
}