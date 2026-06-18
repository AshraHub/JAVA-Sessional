class IdCard {
    String name;
    String id;
    String department;
    String institution;

    IdCard(String name, String id, String department, String institution) {
        this.name = name;
        this.id = id;
        this.department = department;
        this.institution = institution;
    }

    void showID() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Department: " + department);
        System.out.println("Institution: " + institution);
    }
}

public class task2 {
    public static void main(String[] args) {
        IdCard student1 = new IdCard("Ashrarul", "E253029", "CCE", "IIUC");

        student1.showID();
    }
}