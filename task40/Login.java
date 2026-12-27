package task40;

import java.util.Scanner;

public class Login {

    private String userName;
    private String password;
    private String lastLoginDate;

    public Login() {
        userName = "Not given";
        password = "Not given";
        lastLoginDate = "Not given";
    }

    public Login(String userName, String password, String lastLoginDate) {
        this.userName = userName;
        this.password = password;
        this.lastLoginDate = lastLoginDate;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getLastLoginDate() {
        return lastLoginDate;
    }

    public void setLastLoginDate(String lastLoginDate) {
        this.lastLoginDate = lastLoginDate;
    }

    public void accept(Scanner sc) {
        System.out.print("Enter login user name: ");
        setUserName(sc.nextLine());
        System.out.print("Enter login password: ");
        setPassword(sc.nextLine());
        System.out.print("Enter last login date: ");
        setLastLoginDate(sc.nextLine());
    }

    public void showHeading(String heading) {
        System.out.println(heading);
    }

    public void show() {
        System.out.println("Login user name : " + userName);
        System.out.println("Login password  : " + password);
        System.out.println("Last login date : " + lastLoginDate);
    }

    public String toString() {
        return "Login[userName=" + userName + ", password=" + password + ", lastLoginDate=" + lastLoginDate + "]";
    }
}
