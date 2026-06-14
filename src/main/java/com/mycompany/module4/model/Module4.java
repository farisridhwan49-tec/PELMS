package com.mycompany.module4.model;

import com.mycompany.module4.Frame.LoginPortal;

public class Module4 {
    public static void main(String[] args) {
        // Program launches directly into the secure login portal frame
        java.awt.EventQueue.invokeLater(() -> {
            new LoginPortal().setVisible(true);
        });
    }
}