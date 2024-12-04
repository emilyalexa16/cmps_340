package com.weblog.ui.views;

public class OptionsAfterLoginView {
    
    public OptionsAfterLoginView() {}

    public void display() {
        System.out.println("Please choose an option, 1-6: ");
        System.out.println("1: List all registered bloggers");
        System.out.println("2: Post a blog");
        System.out.println("3: List all blogs (both private and public) by all bloggers");
        System.out.println("4: Add readers/followers");
        System.out.println("5: Read a blogger's blogs");
        System.out.println("6: Exit");
    }
}
