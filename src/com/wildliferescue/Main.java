package com.wildliferescue;

import com.wildliferescue.ui.ConsoleMenu;

import java.util.Scanner;

//starts the Urban Wildlife Rescue Coordination System.
public class Main {

    public static void main(String[] args) {
        //try with resources
        try (Scanner scanner = new Scanner(System.in)) {
            ConsoleMenu menu = new ConsoleMenu(scanner);
            menu.start();
        }
    }
}