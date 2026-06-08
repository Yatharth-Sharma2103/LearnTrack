package com.airtribe.learntrack.entity;

public class Student extends Person {
    private int batch;
    private boolean active;

    public Student(String id, String firstName, String lastName, int batch) {
        super(id, firstName, lastName, null);
        this.batch = batch;
        this.active = true;
    }

    public Student(String id, String firstName, String lastName, String email, int batch) {
        super(id, firstName, lastName, email);
        this.batch = batch;
        this.active = true;
    }

    public int getBatch() {
        return batch;
    }

    public void setBatch(int batch) {
        this.batch = batch;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String getDisplayName() {
        return "[Student] " + getFirstName() + " " + getLastName();
    }

    @Override
    public String toString() {
        return "Student{" +
                "id='" + getId() + '\'' +
                ", name='" + getFirstName() + " " + getLastName() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", batch=" + batch +
                ", active=" + active +
                '}';
    }
}
