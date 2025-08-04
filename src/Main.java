import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int staffNumber;
        String staffLocation;


        System.out.println("Enter the staff hiring location");
        staffLocation = scanner.nextLine();

        System.out.println("Enter the current staff number");
        staffNumber = scanner.nextInt();

        StaffHiring staffHiring = new StaffHiring(staffNumber,staffLocation);
        staffHiring.printStaffHiring();


}

}