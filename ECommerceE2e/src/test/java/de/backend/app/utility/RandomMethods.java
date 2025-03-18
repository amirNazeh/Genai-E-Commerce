package de.backend.app.utility;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class RandomMethods {

    public static int generateRandomNumber(int num){
        Random random = new Random();
        return random.nextInt(num);
    }

    public static String generateRandomText(int length) {
        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder sb = new StringBuilder();
        Random random = new Random();

        for (int i = 0; i < length; i++) {
            sb.append(characters.charAt(random.nextInt(characters.length())));
        }
        return sb.toString();
    }
    public static String generateRandomDimensions() {
        Random random = new Random();
        int num1 = random.nextInt(100); // Random number between 0 and 99
        int num2 = random.nextInt(100);
        int num3 = random.nextInt(100);
        return num1+"*"+num2+"*"+num3;
    }

    public static String getStartDateInPast(int numberOfDays) {
        LocalDate today = LocalDate.now();
        LocalDate pastDate = today.minusDays(numberOfDays);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        return pastDate.format(formatter);
    }

    public static String getStartDate() {
        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        return today.format(formatter);
    }

    public static String getEndDate(int numberOfDays) {
        LocalDate today = LocalDate.now();
        LocalDate futureDate = today.plusDays(numberOfDays);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        return futureDate.format(formatter);
    }
}
