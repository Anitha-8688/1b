
class Student {
    String name;
    int age;

    void setDetails(String n, int a) {
        name = n;
        age = a;
    }

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

public class student {
    public static void main(String[] args) {

        Student s1 = new Student();
        Student s2 = new Student();

        s1.setDetails("Anitha", 20);
        s2.setDetails("Ami", 42);

        s1.displayDetails();
        s2.displayDetails();
    }
}

