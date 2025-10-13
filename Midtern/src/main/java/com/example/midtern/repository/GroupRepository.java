package main.java.com.example.midtern.repository;
import com.example.demo.entity.GroupEntity;
import org.springframework.data.jpa.repository.JpaRepository;
public interface GroupRepository extends JpaRepository<GroupEntity, Long> {}