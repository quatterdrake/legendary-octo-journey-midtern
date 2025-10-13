package main.java.com.example.midtern.repository;
import com.example.demo.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CourseRepository extends JpaRepository<Course, Long> {}