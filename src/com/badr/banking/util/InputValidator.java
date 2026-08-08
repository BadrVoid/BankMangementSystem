package com.badr.banking.util;

import java.util.Scanner;
import java.util.regex.Pattern;

public class InputValidator {

    private final Scanner scanner;

    public InputValidator(Scanner scanner) {
        this.scanner = scanner;
    }

    public int readInt() {

        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. Enter an integer: ");
            scanner.next();
        }

        int value = scanner.nextInt();
        scanner.nextLine();

        return value;
    }

    public int readPositiveInt() {

        while (true) {

            int value = readInt();

            if (value > 0) {
                return value;
            }

            System.out.print("Value must be greater than zero: ");
        }
    }

    public long readLong() {

        while (!scanner.hasNextLong()) {
            System.out.print("Invalid input. Enter a number: ");
            scanner.next();
        }

        long value = scanner.nextLong();
        scanner.nextLine();

        return value;
    }

    public long readPositiveLong() {

        while (true) {

            long value = readLong();

            if (value > 0) {
                return value;
            }

            System.out.print("Value must be greater than zero: ");
        }
    }

    public double readDouble() {

        while (!scanner.hasNextDouble()) {
            System.out.print("Invalid input. Enter a number: ");
            scanner.next();
        }

        double value = scanner.nextDouble();
        scanner.nextLine();

        return value;
    }

    public double readPositiveDouble() {

        while (true) {

            double value = readDouble();

            if (value > 0) {
                return value;
            }

            System.out.print("Value must be greater than zero: ");
        }
    }


    public String readString() {
        return scanner.nextLine();
    }

    public String readNonEmptyString() {

        while (true) {

            String value = scanner.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.print("Input cannot be empty. Try again: ");
        }
    }

    public String readEmail() {

        while (true) {

            String email = scanner.nextLine().trim();

            if (isValidEmail(email)) {
                return email;
            }

            System.out.print("Invalid email. Try again: ");
        }
    }

    public String readPhone() {

        while (true) {

            String phone = scanner.nextLine().trim();

            if (isValidPhone(phone)) {
                return phone;
            }

            System.out.print("Invalid phone number. Try again: ");
        }
    }

    private boolean isValidEmail(String email) {

        return Pattern.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$",
                email
        );
    }

    private boolean isValidPhone(String phone) {

        return Pattern.matches(
                "^\\+?[0-9]{10,15}$",
                phone
        );
    }
}