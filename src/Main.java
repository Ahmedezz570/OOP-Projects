public class Main {
    public static void main(String[] args) {
        Student student1 = new Student("Ali" , "123");
        Student student2 = new Student("Ezz" , "1234");
        Student student3 = new Student("Ahmed" , "12345");


        System.out.println(student1.logIn(1 , "123"));   // true


        System.out.println(student2.logIn(2 , "wrong")); // false


        System.out.println(student3.logIn(3 , "12345")); // true
    }
}
