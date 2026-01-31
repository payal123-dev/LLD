package Entity;

public class User {

    int userId;
    String userName;

    String drivingLicenseNo;

    public User(int userId, String userName, String drivingLicenseNo) {
        this.userId = userId;
        this.userName = userName;
        this.drivingLicenseNo = drivingLicenseNo;
    }

    public int getUserId() {
        return userId;
    }

    public String getUserName() {
        return userName;
    }

    public String getDrivingLicenseNo() {
        return drivingLicenseNo;
    }
}
