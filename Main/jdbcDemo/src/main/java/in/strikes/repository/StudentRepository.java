package in.strikes.repository;

import in.strikes.model.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentRepository {
    String url = "jdbc:mysql://localhost:3306/student_db1";
    String username = "root";
    String password = "password";
    // CREATE
    public void createStudent(Student student) {
        String sql = """
                         INSERT INTO students(name, email, age)
                         VALUES(?, ?, ?)
                         """;
        try (
                Connection connection = DriverManager.getConnection(url, username, password);

                PreparedStatement preparedStatement =
                        connection.prepareStatement(sql);
        ) {

            preparedStatement.setString(1, student.getName());
            preparedStatement.setString(2, student.getEmail());
            preparedStatement.setInt(3, student.getAge());

            int rowAffected = preparedStatement.executeUpdate();

            if(rowAffected == 1) {
                System.out.println("Create Student successful");
            }
            else {
                System.out.println("Create Student failed");
            }
        }
        catch(SQLException e) {
            System.out.println("Database connection failed");
            e.printStackTrace();
        }

    }

    // UPDATE
    public void updateStudent(Student student, Long id) {
        String sql = """
                     UPDATE students
                     SET name = ?,
                         email = ?,
                         age = ?
                     WHERE id = ?
                     """;
        try(
                Connection connection = DriverManager.getConnection(url, username, password);
                PreparedStatement preparedStatement =
                        connection.prepareStatement(sql);
        ) {

            preparedStatement.setString(1, student.getName());
            preparedStatement.setString(2, student.getEmail());
            preparedStatement.setInt(3, student.getAge());
            preparedStatement.setLong(4, id);

            int rowAffected =  preparedStatement.executeUpdate();

            if(rowAffected == 1) {
                System.out.println("Update operation successful");
            }
            else {
                System.out.println("Updation failed");
            }
        }
        catch(SQLException e) {
            System.out.println("Database connection failed");
            e.printStackTrace();
        }
    }

    // DELETE
    public void deleteStudent(Long id) {
        String sql = """
            DELETE from students WHERE id = ?
        """;

        try(
                Connection connection = DriverManager.getConnection(url, username, password);
                PreparedStatement preparedStatement =
                        connection.prepareStatement(sql);
        ) {

            preparedStatement.setLong(1, id);

            int rowAffected = preparedStatement.executeUpdate();

            if(rowAffected == 1) {
                System.out.println("Delete operation successful");
            }
            else {
                System.out.println("Deletion failed");
            }
        }
        catch(SQLException e) {
            System.out.println("Database connection failed");
            e.printStackTrace();
        }
    }

    // READ(SELECT)
    public void getStudentById(Long id) {

        String sql = """
                SELECT id, name, email, age FROM students
                WHERE id = ?
                """;

        try(
                Connection connection = DriverManager.getConnection(url, username, password);
                PreparedStatement preparedStatement =
                        connection.prepareStatement(sql);
        ) {

            preparedStatement.setLong(1, id);

            try(ResultSet resultSet = preparedStatement.executeQuery()) {
                if(resultSet.next()) {
                    Student student = mapRow(resultSet);
                    System.out.println(student);
                }
            }
        }
        catch(SQLException e) {
            System.out.println("Database connection failed");
            e.printStackTrace();
        }
    }

    public void getStudent() {

        String sql = """
                SELECT id, name, email, age FROM students
                """;

        try(
                Connection connection = DriverManager.getConnection(url, username, password);
                PreparedStatement preparedStatement =
                        connection.prepareStatement(sql);
        ) {

            try(ResultSet resultSet = preparedStatement.executeQuery()) {
                List<Student> studentList = new ArrayList<>();

                while(resultSet.next()) {
                    Student student = mapRow(resultSet);
                    studentList.add(student);
                    System.out.println(student);
                }
            }
        }
        catch(SQLException e) {
            System.out.println("Database connection failed");
            e.printStackTrace();
        }
    }

    // General purpose(CURD)
    public void completeCRUD() {
        try {
            Connection connection = DriverManager.getConnection(url, username, password);
            Statement statement = connection.createStatement();

            String sql = "SELECT id, name, email, age " +
                    "FROM students where id = 7";

            boolean result = statement.execute(sql);

            if(result) {
                ResultSet resultSet = statement.getResultSet();
            }
            else {
                int rowAffected = statement.getUpdateCount();
            }

            connection.close();
        }
        catch(SQLException e) {
            System.out.println("Database connection failed");
            e.printStackTrace();
        }
    }

    private Student mapRow(ResultSet resultSet) throws SQLException {
        Student student = new Student();

        student.setId(resultSet.getLong("id"));
        student.setName(resultSet.getString("name"));
        student.setEmail(resultSet.getString("email"));
        student.setAge(resultSet.getInt("age"));

        return student;
    }
    /*public void createStudent(Student student){
        try{ // Insert
           Connection connection = DriverManager.getConnection(url, username, password);

            Statement statement = connection.createStatement();
            // first method
            String sql = "INSERT INTO students(name, email, age)"+
                    "VALUES ('Ram', 'ram@gmail.com', 20)";

            // second method
           // String sql = """
            //             INSERT INTO students(name, email, age)
           //              VALUES('%s', '%s', '%d')
           //              """.formatted(student.getName(),
           //                 student.getEmail(), student.getAge());

            int result = statement.executeUpdate(sql);

            if(result == 1){
                System.out.println("Database connected successfully ");
            }
            else{
                System.out.println("Creation  failed");
            }
             connection.close();
        }


        catch (SQLException e){
            System.out.println("Database connection failed");
            e.printStackTrace();
        }

    }*/


   /*public void updateStudent(Student student) {
        try{ 
           
            Connection connection = DriverManager.getConnection(url, username, password);

            Statement statement = connection.createStatement();
            String sql  = "UPDATE students SET age = 22 "+
                    "WHERE ID = 1";
            int result = statement.executeUpdate(sql);

            if(result == 1){
                System.out.println("Update operation   successfully ");
            }
            else{
                System.out.println("Update   failed");
            }
            connection.close();
        }

        catch (SQLException e){
            System.out.println("Database connection failed");
            e.printStackTrace();
        }

    }*/
    /*public void deleteUser() {
        try{
            Connection connection = DriverManager.getConnection(url, username, password);

            Statement statement = connection.createStatement();
            String sql = "DELETE from students WHERE id = 1";

            int result = statement.executeUpdate(sql);

            if(result == 1){
                System.out.println("Delete operation  successfully ");
            }
            else{
                System.out.println("Delection  failed");
            }
            connection.close();
        }
        catch (SQLException e){
            System.out.println("Database connection failed");
            e.printStackTrace();
        }
    }*/


}
