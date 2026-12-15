package in.strikes;

import in.strikes.model.Student;
import in.strikes.repository.StudentRepository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args){

        StudentRepository studentRepository = new StudentRepository();
        //studentRepository.createUser();
        //studentRepository.createStudent(new Student(20, "ram@gmail.com", "Ram"));
        //studentRepository.updateUser();
        //studentRepository.deleteUser();

        studentRepository.createStudent(new Student("Rohan", "rohan@gmail.com", 21));

//        studentRepository.updateStudent(
//                new Student("Rohit Negi", "rohit@gmail.com", 26), 8L);

        //studentRepository.deleteStudent(9L);

        studentRepository.getStudent();





    }
}
// jdbc:mysql://localhost:3306/