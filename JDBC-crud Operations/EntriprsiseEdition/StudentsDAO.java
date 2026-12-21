import java.util.*;
import java.util.sql.*;
public  class StudentsDAO{
    private String url;
    private String username;
    private String password;

    public StudentsDAO(String url, String username, String password) {
        this.url = url;
        this.username = username;
        this.password = password;
    }
    public void createQuery(){
        String sql ="CREATE TABLE Students (" +
                "stu_id BIGINT PRIMARY KEY AUTO_INCREMENT," +
                "stu_name VARCHAR(100)," +
                "stu_dep VARCHAR(100)" +
                ")";
        try(Connection con =DriverManager.getConnection(url,username,password);
            PreparedStatement ps=con.prepareStatement(sql)){
            ps.executeUpdate();
            System.out.println("Succesfully Created the students table");
        }
        catch (Exception e){
            System.out.println("Exception ocuured");
            e.printStackTrace();
        }
    }
    public void insertData(String name,String dep){
        String sql="INSERT INTO Students(stu_name,stu_dep)" +
                "VALUES(?,?)";
        try(Connection con =DriverManager.getConnection(url,username,password);
         PreparedStatement ps=con.prepareStatement(sql)){
            ps.setString(1,name);
            ps.setString(2,dep);
            int rw=ps.executeUpdate();
            if(rw>0){
                System.out.println("Succefully Inserted the employee details");
            }
        } catch(Exception e){
            System.out.println("Sql Exception has been occured");
        }
    }
    public void updation(String newdep,long id){
        String sql="UPDATE Students " +
                "SET stu_dep=?" +
                " WHERE stu_id=?";
        try(Connection con=DriverManager.getConnection(url,username,password);
        PreparedStatement ps=con.prepareStatement(sql)){
            ps.setString(2,newdep);
            ps.setLong(1,id);
            int rw= ps.executeUpdate();
            if(rw>0){
                System.out.println("Succesfully updated");
            }
        } catch (Exception e){
            System.out.println("Not updated sql error occures");
            e.printStackTrace();
        }
    }
    public void delete(long id){
        String sql="DELETE FROM Students WHERE stu_id=?";
        try(Connection con=DriverManager.getConnection(url,username,password);
        PreparedStatement ps= con.prepareStatement(sql)){
            ps.setLong(1,id);
            int rw=ps.executeUpdate();
            if(rw>0){
                System.out.println("Succesfully deleted the row");
            }
        }catch (Exception e){
            System.out.println("Exception has been occured");
            e.printStackTrace();
        }
    }
    public Student readSingle(long id){
        String sql="SELECT * FROM Students WHERE stu_id=?";
        try(Connection con =DriverManager.getConnection(url,username,password);
        PreparedStatement ps= con.prepareStatement(sql)){
            try(ResultSet rs=ps.executeQuery()){
                if(rs.next()){
                    Student st=sample(rs);
                    System.out.println(st);
                    return st;
                }
            }
        }
        catch (Exception e){
            System.out.println("Sql Exception has occures");
            e.printStackTrace();
        }
        return null;
    }
    public List<Student> retriveAll(){
        String sql="SELECT * FROM Student";
        List<Student> li=new ArrayList<>();
        try(Connection con =DriverManager.getConnection(url,username,password);
        PreparedStatement ps= con.prepareStatement(sql)){
           ResultSet res= ps.executeQuery();
           while (res.next()){
               li.add(simple(res));
           }
        }
        catch (Exception e){
            e.printStackTrace();
        }
        return li;
    }
    private Student sample(ResultSet rs) throws SQLException{
        Student st1=new Student();
        st1.setStu_id(rs.getLong("stu_id"));
        st1.setStu_name(rs.getString("stu_name"));
        st1.setStu_dep(rs.getString("stu_dep"));
        return st1;
    }
    private Student simple(ResultSet res) throws SQLException{
        Student st2=new Student();
        st2.setStu_id(res.getLong("stu_id"));
        st2.setStu_name(res.getString("stu_name"));
        st2.setStu_dep(res.getString("stu_dep"));
        return st2;
    }
}
