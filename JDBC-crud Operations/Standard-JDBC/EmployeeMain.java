public class EmployeeMain{
    public static void main(String[] args) {
        String url="url";
        String username="root";
        String password="root";
        EmployeeDAO emp=new EmployeeDAO(url,username,password);
        emp.Create();
        emp.insert();
        emp.update();
        emp.delete();
        emp.retrive();
        emp.notifyAll();
    }
}