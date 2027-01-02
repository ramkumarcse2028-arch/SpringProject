package in.strikes.SimpleProjectDemo.service;

import in.strikes.SimpleProjectDemo.entity.StudentEntity;
import in.strikes.SimpleProjectDemo.repository.StudentRepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Save student
    public StudentEntity saveStudent(StudentEntity student) {
        return studentRepository.save(student);
    }

    // Get all students
    public List<StudentEntity> getAllStudents() {
        return studentRepository.findAll();
    }

    // Get student by ID
    public StudentEntity getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Student not found"));
    }

    // Delete student
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

}
