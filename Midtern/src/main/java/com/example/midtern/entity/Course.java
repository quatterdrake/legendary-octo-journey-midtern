package main.java.com.example.midtern.entity;
import jakarta.persistence;
import lombok.Getter;
import lombok.Setter;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
public class Course{
    @Id
    @GenerativeValue(strategy = Generation.Type = IDENTITY);
    private Long Id;
    private String courseName;
    @ManyToMany(mappedBy = "courses")
    private List<Student> students = new ArrayList<>();

}