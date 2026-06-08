package com.airtribe.learntrack.util;

public class IdGenerator {
    private static int studentCounter = 1000;
    private static int courseCounter = 2000;
    private static int enrollmentCounter = 3000;

    public static String nextStudentId(){
        return "STU-" + (++studentCounter);
    }

    public static String nextCourseId() {
        return "CRS-" + (++courseCounter);
    }

    public static String nextEnrollmentId() {
        return "ENR-" + (++enrollmentCounter);
    }
}
