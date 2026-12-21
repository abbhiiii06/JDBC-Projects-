public class Students{
    private long stu_id;
    private String stu_name;
    private String stu_dep;

    public long  getStu_id() {
        return stu_id;
    }

    public void setStu_id(long  stu_id) {
        this.stu_id = stu_id;
    }

    public String getStu_name() {
        return stu_name;
    }

    public void setStu_name(String stu_name) {
        this.stu_name = stu_name;
    }

    public String getStu_dep() {
        return stu_dep;
    }

    public void setStu_dep(String stu_dep) {
        this.stu_dep = stu_dep;
    }

    @Override
    public String toString() {
        return "Student{" +
                "stu_id=" + stu_id +
                ", stu_name='" + stu_name + '\'' +
                ", stu_dep='" + stu_dep + '\'' +
                '}';
    }
}
