class Student {
    private String name;
    private String id;
    private double cgpa;

    public void setName(String n) {
        name = n;
    }

    public void setId(String i) {
        id = i;
    }

    public void setCgpa(double c) {
        cgpa = c;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public double getCgpa() {
        return cgpa;
    }
}

public class task1 {
    public static void main(String[] args) {

        Student s1 = new Student();

        s1.setName("Ashrarul");
        s1.setId("E253029");
        s1.setCgpa(3.526);

        System.out.println("Student Name: " + s1.getName());
        System.out.println("Student ID : " + s1.getId());
        System.out.println("Student CGPA: " + s1.getCgpa());
    }
}