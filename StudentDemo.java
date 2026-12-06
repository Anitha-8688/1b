class Student{
    String name;
    int age;

    void setDetails(String n,int a){
        name=n;
        age=a;
    }
    void displayDetails(){
        System.out.println("Name:"+name+"Age:"+age);
    }
}
public class StudentDemo{
    public static void main(String args[]){
        Student s1=new Student();
        Student s2=new Student();

        s1.setDetails("Anitha",20);
        s2.setDetails("jesika",20);

        s1.displayDetails();
        s2.displayDetails();
    }
}