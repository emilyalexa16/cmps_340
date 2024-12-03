package com.weblog.ui.views;

public class OptionsAfterLoginView {
    
    public OptionsAfterLoginView() {}

    public void display() {
        System.out.println("Please choose an option, 1-4: ");
        System.out.println("1: List all registered bloggers");
        System.out.println("2: Post a blog");
        System.out.println("3: List all blogs (both private and public) by all bloggers");
        System.out.println("4: Exit");
    }
}
