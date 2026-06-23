package com.example.schoolfees;

public class FeesProfile {
    public String userPName, userPMatric, userAmount, userAcc;

    public FeesProfile()
    {

    }

    public FeesProfile(String userPName, String userPMatric, String userAmount, String userAcc) {
        this.userPName = userPName;
        this.userPMatric = userPMatric;
        this.userAmount = userAmount;
        this.userAcc = userAcc;
    }

    public String getUserPName() {
        return userPName;
    }

    public void setUserPName(String userPName) {
        this.userPName = userPName;
    }

    public String getUserPMatric() {
        return userPMatric;
    }

    public void setUserPMatric(String userPMatric) {
        this.userPMatric = userPMatric;
    }

    public String getUserAmount() {
        return userAmount;
    }

    public void setUserAmount(String userAmount) {
        this.userAmount = userAmount;
    }

    public String getUserAcc() {
        return userAcc;
    }

    public void setUserAcc(String userAcc) {
        this.userAcc = userAcc;
    }
}
