public class Demo{
   public static void main(String[] args){
        Student s1 = new Student(1, "John");
        Student s2 = new Student(2, "Alice");
        
        System.out.println("Student 1: Roll: " + s1.getRoll() + ", Name: " + s1.getName());
        System.out.println("Student 2: Roll: " + s2.getRoll() + ", Name: " + s2.getName());
    }
}