package com.smartinv;
import com.smartinv.controller.MainController;
import com.smartinv.view.ConsoleView;

public class Main {
    public static void main(String[] args) {
        try {
            MainController controller = new MainController();
            ConsoleView view = new ConsoleView(controller);
            view.start();
        } catch (Exception e) {
            System.err.println("Failed to start application: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
//my first git push


