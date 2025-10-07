package com.elemental;


import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;


public class MyFrame extends JFrame implements ActionListener{
    JButton myButton;
    GameMap map;

    MyFrame(){
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(600,600);
        this.setLayout(null);
        // --- initialize materials ---
            // --- initialize game map ---
            map = new GameMap();
            // --- initialize button ---
            myButton = new JButton("update");
            myButton.setBounds(430, 500, 70, 40);
            myButton.addActionListener(this);


        // --- add components to frame ---
        this.add(map);
        this.add(myButton);

        // --- launch frame ---
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == myButton){
            System.out.println("Button Pressed");
            map.gameUpdate();
        }
    }
}
