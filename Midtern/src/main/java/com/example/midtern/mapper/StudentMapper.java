package main.java.com.example.midtern.mapper;
import com.example.demo.dto.StudentDto;
import com.example.demo.entity.Student;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
@Mapper(componentModel = "spring")
public interface StudentMapper {
    @Mapping(source = "group.groupName", target = "groupName")
    StudentDto toDto(Student student);
}