package kz.cinema;
import kz.cinema.database.DatabaseManager;import kz.cinema.view.LoginFrame;import javax.swing.*;
public class Main {public static void main(String[] args){DatabaseManager.initialize();SwingUtilities.invokeLater(()->{try{UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());}catch(Exception ignored){}new LoginFrame().setVisible(true);});}}
