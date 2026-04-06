// Studentcls.java (first file)
public class Studentcls {
    private int id;
    private String name;
    private String dept;
    private int mark;

    public Studentcls(int id, String name, String dept, int mark) {
        this.id = id;
        this.name = name;
        this.dept = dept;
        this.mark = mark;
    }

    public void display() {
        System.out.printf("ID: %d, Name: %s, Dept: %s, Mark: %d%n", id, name, dept, mark);
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDept() { return dept; }
    public int getMark() { return mark; }
}
