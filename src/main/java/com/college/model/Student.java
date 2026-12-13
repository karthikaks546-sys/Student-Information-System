package com.college.model;

/** Simple model (POJO) class that represents one row of the students table. */
public class Student {
    private int studentId;
    private String name;
    private String usn;
    private String email;
    private String branch;
    private int semester;

    public Student() { }

    public Student(int studentId, String name, String usn, String email, String branch, int semester) {
        this.studentId = studentId;
        this.name = name;
        this.usn = usn;
        this.email = email;
        this.branch = branch;
        this.semester = semester;
    }

    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getUsn() { return usn; }
    public void setUsn(String usn) { this.usn = usn; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getBranch() { return branch; }
    public void setBranch(String branch) { this.branch = branch; }

    public int getSemester() { return semester; }
    public void setSemester(int semester) { this.semester = semester; }
}
