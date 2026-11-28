package org.sai.Repo;

import org.sai.model.Student;

import java.sql.*;

public class StudentRepo {
    String url = "jdbc:mysql://localhost:3306/student_db";
    String user = System.getenv("DB_USER");
    String pass = System.getenv("DB_PASSWORD");
    public void createStudent(Student student) {
        String query =
                "INSERT INTO students (name, email, age) " +
                        "VALUES (?,?,?)";

        try(Connection con = DriverManager.getConnection(url, user, pass);
            PreparedStatement preparedStatement=con.prepareStatement(query))
        {
            preparedStatement.setString(1,student.getName());
            preparedStatement.setString(2,student.getEmail());
            preparedStatement.setInt(3,student.getAge());

            int rows = preparedStatement.executeUpdate();

            System.out.println(rows + " row inserted");
        }catch (SQLException e){
            System.out.println("Failed to connect"+e);
        }
    }
    public void UpdateStudent(Student student,int id) {
        String query =
                "UPDATE students SET name=?,email=?, age = ? WHERE id = ?";
        try(Connection con = DriverManager.getConnection(url, user, pass);
            PreparedStatement preparedStatement=con.prepareStatement(query);)
        {
            preparedStatement.setString(1,student.getName());
            preparedStatement.setString(2,student.getEmail());
            preparedStatement.setInt(3,student.getAge());
            preparedStatement.setInt(4,id);

            int rows = preparedStatement.executeUpdate();

            System.out.println(rows + " row Updated");
        }catch (SQLException e){
            System.out.println("Failed to connect"+e);
        }

    }
    public void deleteStudent(int id) {
        String query =
                "delete from students where id=?";
        try(Connection con = DriverManager.getConnection(url, user, pass);
            PreparedStatement preparedStatement=con.prepareStatement(query))
        {
            preparedStatement.setInt(1,id);

            int rows = preparedStatement.executeUpdate();

            System.out.println(rows + " row deleted");
        }catch (SQLException e){
            System.out.println("Failed to connect"+e);
        }
    }
    public void getStudentById(int id) {
        String query ="select * from students where id=?";
        try(Connection con = DriverManager.getConnection(url, user, pass);
                PreparedStatement preparedStatement=con.prepareStatement(query)) {

            preparedStatement.setInt(1,id);


            ResultSet rs = preparedStatement.executeQuery();

            if (rs.next()) {
                System.out.println(mapToRow(rs));
            } else {
                System.out.println("Student not found");
            }




        }catch (SQLException e){
            System.out.println("Failed to connect"+e);
        }


        }
    public void getStudents() {
        String query ="select * from students";
        try(Connection con = DriverManager.getConnection(url, user, pass);
            PreparedStatement preparedStatement=con.prepareStatement(query)) {
            ResultSet rs=preparedStatement.executeQuery();
            while(rs.next()){
           System.out.println(mapToRow(rs));
            }




        }catch (SQLException e){
            System.out.println("Failed to connect"+e);
        }



    }

    private Student mapToRow(ResultSet rs)throws SQLException{

            return new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getInt("age")
            );
        }
  }


