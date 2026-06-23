package com.example.schoolfees;

public class UserProfile {
    public String userMatric, userEmail, userName, userNumber;

    public UserProfile()
    {

    }

    public UserProfile(String userMatric, String userEmail, String userName, String userNumber) {
        this.userMatric = userMatric;
        this.userEmail = userEmail;
        this.userName = userName;
        this.userNumber = userNumber;
    }


    public String getUserMatric() {
        return userMatric;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public String getUserName() {
        return userName;
    }

    public String getUserNumber() {
        return userNumber;
    }
}
