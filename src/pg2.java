import java.util.Scanner;

public class pg2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double salary, bonus = 0;
        int years;

        System.out.print("Enter Salary: ");
        salary = sc.nextDouble();

        System.out.print("Enter Years of Service: ");
        years = sc.nextInt();

        if(years > 5) {
            bonus = salary * 0.05;
        }

        System.out.println("Bonus Amount: " + bonus);
    }
}