package ui;

//import com.formdev.flatlaf.FlatDarculaLaf;
//import com.formdev.flatlaf.FlatDarkLaf;
//import com.formdev.flatlaf.FlatIntelliJLaf;
//import com.formdev.flatlaf.FlatLightLaf;
import model.EventLog;
import model.Event;
import javax.swing.*;
import java.awt.*;

public class LogoSplashScreen extends JFrame {


    public LogoSplashScreen() {
        setUndecorated(true);

        ImageIcon logoIcon = new ImageIcon(getClass().getResource("/resources/logo.png"));
        Image scaledImage = logoIcon.getImage().getScaledInstance(350, 350, Image.SCALE_SMOOTH); // Scale to 100x100
        ImageIcon resizedIcon = new ImageIcon(scaledImage);

        JLabel logoLabel = new JLabel(resizedIcon);
        add(logoLabel);
        pack();
        setLocationRelativeTo(null);
    }





    public static void main(String[] args) {
        registerShutdownHook();
        launchSplashAndApplication();
    }

    private static void registerShutdownHook() {
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            EventLog eventLog = EventLog.getInstance();
            for (Event event : eventLog) {
                System.out.println(event);
            }
        }));
    }

    private static void launchSplashAndApplication() {
        showSplashScreen();
       // setLookAndFeel(2); // Or pass the theme index based on user choice or configuration
        launchFinanceTrackerGUI();
    }

    private static void showSplashScreen() {
        LogoSplashScreen splash = new LogoSplashScreen();
        splash.setVisible(true);
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            // Consider a better exception handling here
            System.err.println("Failed to display splash screen: " + e.getMessage());
        }
        splash.dispose();
    }

//    private static void setLookAndFeel(int themeIndex) {
//        try {
//            switch (themeIndex) {
//                case 1:
//                    UIManager.setLookAndFeel(new FlatDarkLaf());
//                    break;
//                case 2:
//                    UIManager.setLookAndFeel(new FlatDarculaLaf());
//                    break;
//                case 3:
//                    UIManager.setLookAndFeel(new FlatLightLaf());
//                    break;
//                case 4:
//                    UIManager.setLookAndFeel(new FlatIntelliJLaf());
//                    break;
//                default:
//                    System.err.println("Unknown theme index: " + themeIndex);
//            }
//        } catch (Exception ex) {
//            System.err.println("Failed to initialize LaF");
//        }
//    }

    private static void launchFinanceTrackerGUI() {
        new FinanceTrackerGUI().setVisible(true);
    }







}