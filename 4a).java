class student{
    String name;
    int age;

    void setDeatils(String n,in a){
        name=n;
        age=a;
    }

    void displayDetails(){
        System.out.println("Name:"+name+"Age:"+age);
    }
}
public class studentdemo{
    public static void main(String[] args){
        student1=new Student();
        student2=new student();

        s1.setDeatils("Anitha",20);
        s2.setDeatils("jesika",19);

        s1.displayDetails();
        s2.displayDetails();
    }
}