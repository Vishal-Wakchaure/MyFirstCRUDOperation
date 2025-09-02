package com.company.helper;

import com.company.entity.Developer;

public class DeveloperIdGenerator {

    public static String generateDeveloperId(Developer developer) {

        String fName = developer.getfName();
        String lName = developer.getlName();
        int YOB = developer.getYearOfBirth(); // int, not String

        char a = lName.charAt(0);
        int b = YOB % 100;  // last 2 digits of year

        // Convert char to String properly
        String developerId = String.valueOf(a) + fName + b;

        System.err.println("username is " + developerId);

        return developerId;
    }
}
