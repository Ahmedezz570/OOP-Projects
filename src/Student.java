public class Student {
    private int id;
    private String name;
    private String password;
    private boolean loggedIn;
    private static int count = 1;
    private static String college = "IT";
    private static int minimalPasswordLength = 6;

    public Student(String name, String password) {
        this.id = count;
        this.name = name;
        this.password = password;
        count++;
    }


    public static boolean checkPassword(String password) {
        if (password.length() < minimalPasswordLength) {
            System.out.println("This password is too weak, please rewrite a new password!");
            return false;
        } else {
            return true;
        }
    }


    public boolean logIn(int enterNo, String enteredPassword) {

        if (!checkPassword(enteredPassword)) {
            return false;
        }


        if (enterNo == id && enteredPassword.equals(password)) {
            loggedIn = true;
            return true;
        } else {
            return false;
        }
    }
}
