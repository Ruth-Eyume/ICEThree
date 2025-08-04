
public abstract class Staff implements IStaff {

    public Staff(int staffNumber, String staffLocation) {

        this.staffNumber = staffNumber;
        this.staffLocation = staffLocation;
    }

    public int staffNumber;
    public String staffLocation;

    public int getStaffNumber() {

        return staffNumber;
    }

    public void setStaffNumber(int staffNumber) {

        this.staffNumber = staffNumber;
    }

    public String getStaffLocation() {

        return staffLocation;
    }

    public void setStaffLocation(String staffLocation) {
        this.staffLocation = staffLocation;
}
}