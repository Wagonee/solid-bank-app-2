package com.example.solidbankapp2.ui.cli;

import com.example.solidbankapp2.domain.AccountType;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.InputMismatchException;
import java.util.Scanner;

@AllArgsConstructor
@Getter
public class MyCLI implements CLIUI {

    private final Scanner scanner;

    @Override
    public AccountType requestAccountType() {
        System.out.println("Write number from 1 to 3 to choose the type of account.");
        System.out.println("1 - SAVING");
        System.out.println("2 - CHECKING");
        while (true) {
            System.out.print("Enter a num: ");
            int num;
            try {
                num = scanner.nextInt();
                scanner.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Entered not a number. Try again.");
                scanner.nextLine();
                continue;
            } catch (Exception e) {
                System.out.println("Non-supported exception. Try again.");
                continue;
            }
            switch (num) {
                case 1 -> {
                    return AccountType.SAVING;
                }
                case 2 -> {
                    return AccountType.CHECKING;
                }
                default -> System.out.println("Number must be from 1 to 2!");
            }
        }
    }

    @Override
    public double requestInitialBalance() {
        System.out.println("Write initial balance for fixed type of account.");
        return getPositiveDouble();
    }

    @Override
    public double requestClientAmount() {
        System.out.println("Write amount of operation.");
        return getPositiveDouble();
    }

    private double getPositiveDouble() {
        while (true) {
            System.out.print("Enter a balance: ");
            double num;
            try {
                num = scanner.nextDouble();
                scanner.nextLine();
                if (num > 0) {
                    return num;
                }
                System.out.println("Entered number must be positive! Try again.");
            } catch (InputMismatchException e) {
                System.out.println("Entered not a double-format. Try again.");
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("Non-supported exception. Try again.");
            }
        }
    }

    @Override
    public String requestClientAccountNumber() {
        System.out.print("Enter account number (e.g., 001000001): ");
        return scanner.nextLine();
    }
}
