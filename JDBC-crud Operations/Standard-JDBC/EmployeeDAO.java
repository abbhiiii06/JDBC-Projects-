import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO{
   private  String url;
   private String username;
   private String password;
   public EmployeeDAO(String url,String username,String password){
       this.url=url;
       this.username=username;
       this.password=password;
   }
   public void Create(){
       try{
           Connection con=DriverManager.getConnection(url,username,password);
           Statement st= con.createStatement();
           String sql="CREATE TABLE Employee(" +
                   "emp_id BIGINT PRIMARY KEY AUTO_INCREMENT," +
                   "emp_name VARCHAR(100)," +
                   "emp_dep VARCHAR(100)," +
                   "emp_salary INT" +
                   ")";
           int result= st.executeUpdate(sql);
           if(result==1){
               System.out.println("Created succesfully");
           }else{
               System.out.println("Not Created ");
           }
           con.close();
       }
       catch (Exception e){
           System.out.println("Data has been Created");
           e.printStackTrace();
       }
   }
   public void insert(){
       try{
           Connection con=DriverManager.getConnection(url,username,password);
           Statement st= con.createStatement();
           String sql="INSERT INTO Employee(emp_name,emp_dep,emp_salary)" +
                   "VALUES('Ashok','IT','78000')," +
                   "('Suresh','Editing','69000')";
           int result= st.executeUpdate(sql);
           if(result==1){
               System.out.println("Succesfully Inserted Data");
           }else{
               System.out.println("not inserted data");
           }
       }
       catch (Exception e){
           System.out.println("Insertion failed");
       }
   }
   public void delete(){
       try {
           Connection con=DriverManager.getConnection(url,username,password);
           Statement st=con.createStatement();
           String sql="DELETE FROM Employee WHERE emp_id = 3";
           int result =st.executeUpdate(sql);
           if(result==1){
               System.out.println("Deletion has beem succesfully completed");
           }else{
               System.out.println("Deletion failde");
           }
           con.close();
       }
       catch (Exception e){
           System.out.println("Deletion error occures");
           e.printStackTrace();
       }
   }
   public void update(){
       String sql="UPDATE  Employee SET emp_salary=10000 WHERE emp_id=1";
       try{
           Connection con=DriverManager.getConnection(url,username,password);
           Statement st= con.createStatement();
           int result=st.executeUpdate(sql);
           if(result==1){
               System.out.println("Succesfully Upadated");
           }else{
               System.out.println("Not updated");
           }
       }
       catch (Exception e){
           System.out.println("Erro coccured in sql ");
           e.printStackTrace();
       }
   }
   public void retrive(){
       try{
           Connection con=DriverManager.getConnection(url,username,password);
           Statement st= con.createStatement();
           String sql="SELECT * FROM Employee WHERE emp_id=1";
           ResultSet resultSet=st.executeQuery(sql);
           resultSet.next();
           Employee emp= MapRow(resultSet);
           System.out.println(emp);
           con.close();
       }
       catch (Exception e){
           System.out.println("error occured in sql syntax");
           e.printStackTrace();
       }
   }
   public void retriveAll(){
       try{
           Connection con=DriverManager.getConnection(url,username,password);
           Statement st= con.createStatement();
           String sql="SELECT * FROM Employee";
           ResultSet resultSet=st.executeQuery(sql);
           List<Employee>list=new ArrayList<>();
           while(resultSet.next()){
               Employee emp=MapRow(resultSet);
               list.add(emp);
           }
           System.out.println(list);
       }
       catch (Exception e){
           System.out.println("Exception has occures");
           e.printStackTrace();
       }
   }
   private Employee MapRow(ResultSet resultSet) throws SQLException{
       Employee emp=new Employee();
       emp.setEmp_id(resultSet.getInt("emp_id"));
       emp.setEmp_name(resultSet.getString("emp_name"));
       emp.setEmp_dep(resultSet.getString("emp_dep"));
       emp.setEmp_salary(resultSet.getInt("emp_salary"));
       return emp;
   }
}