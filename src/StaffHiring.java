public class StaffHiring extends Staff {
    public StaffHiring(int staffNumber, String staffLocation) {
        super(staffNumber, staffLocation);
    }

    @Override
    public String getStaffHiringProcess() {

        if (staffNumber < 20) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
        return "";
    }


    public void printStaffHiring() {
        System.out.print("Staff Hiring Report"+"\n");
        System.out.print("*********************************"+"\n");
        System.out.print("staff Location:" + getStaffLocation()+"\n");
        System.out.print("Staff Number:" + getStaffNumber()+"\n");
        System.out.print("Staff Hiring:"); getStaffHiringProcess();


}
}