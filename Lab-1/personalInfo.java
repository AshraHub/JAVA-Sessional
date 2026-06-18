public class personalInfo {

    static class Person {
        String name;
        String student_id;
        int age;
        String email;
        String phone;
        String address;

        Person(String name, String student_id, int age, String email, String phone, String address) {
            this.name = name;
            this.student_id = student_id;
            this.age = age;
            this.email = email;
            this.phone = phone;
            this.address = address;
        }

        void display() {
            System.out.println("===== Personal Information =====");
            System.out.println("Name: " + name);
            System.out.println("Student ID: " + student_id);
            System.out.println("Age: " + age);
            System.out.println("Email: " + email);
            System.out.println("Phone: " + phone);
            System.out.println("Address: " + address);
        }
    }

    public static void main(String[] args) {
        Person person = new Person(
            "Mohammed Ashrarul Huda",
            "E253029",
            20,
            "1234@gmail.com",
            "655778588",
            "Bangladesh, Chittagong"
        );

        person.display();
    }
}