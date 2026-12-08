package com.carrental.frontend;

import javax.swing.SwingUtilities;
import com.carrental.frontend.view.MainFrame;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}
