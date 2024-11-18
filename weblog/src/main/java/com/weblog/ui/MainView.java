package com.weblog.ui;

import java.util.Scanner;

public class MainView {
    private int choice = -1;
    private Scanner kb = new Scanner(System.in);

    public void display(String message) {
        System.out.println(message);
        System.out.println("1: Register as a blogger");
        System.out.println("2: List all registered bloggers");
        System.out.println("3: Post a blog");
        System.out.println("4: List all blogs (both private and public) by all bloggers");
        System.out.println("5: Exit");
        choice = kb.nextInt();
    }

    public int getUserChoice() { return choice; }
}
