package com.example.spring;

public class Student {
    int stuId;
    String stuName;
    int marks;
    public Student() {
    }
    public Student(int stuId, String stuName, int marks) {
        this.stuId = stuId;
        this.stuName = stuName;
        this.marks = marks;
    }
    public int getStuId() {
        return stuId;
    }
    public void setStuId(int stuId) {
        this.stuId = stuId;
    }
    public String getStuName() {
        return stuName;
    }
    public void setStuName(String stuName) {
        this.stuName = stuName;
    }
    public int getMarks() {
        return marks;
    }
    public void setMarks(int marks) {
        this.marks = marks;
    }
    @Override
    public String toString() {
        return "Student [stuId=" + stuId + ", stuName=" + stuName + ", marks=" + marks + "]";
    }

    
}
