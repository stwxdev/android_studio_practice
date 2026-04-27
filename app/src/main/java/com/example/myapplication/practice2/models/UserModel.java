package com.example.myapplication.practice2.models;

import androidx.databinding.BaseObservable;
import androidx.databinding.Bindable;

import com.example.myapplication.BR;

public class UserModel extends BaseObservable {
    private String firstName;
    private String lastName;
    private int age;
    private String passportNo;

    public UserModel(String firstName, String lastName, int age, String passportNo) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.passportNo = passportNo;
    }

    @Bindable
    public String getFirstName() {
        return firstName;
    }

    @Bindable
    public String getLastName() {
        return lastName;
    }

    @Bindable
    public int getAge() {
        return age;
    }

    @Bindable
    public String getPassportNo() {
        return passportNo;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
        notifyPropertyChanged(BR.firstName);
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
        notifyPropertyChanged(BR.lastName);
    }

    public void setAge(int age) {
        this.age = age;
        notifyPropertyChanged(BR.age);
        notifyPropertyChanged(BR.ageStr);
    }

    @Bindable
    public String getAgeStr() {
        return String.valueOf(age);
    }

    public void setAgeStr(String ageStr) {
        try {
            this.age = Integer.parseInt(ageStr.trim());
        } catch (NumberFormatException e) {
            this.age = 0;
        }
        notifyPropertyChanged(BR.ageStr);
        notifyPropertyChanged(BR.age);
    }

    public void setPassportNo(String passportNo) {
        this.passportNo = passportNo;
        notifyPropertyChanged(BR.passportNo);
    }
}
