package com.elemental;


import java.awt.Color;
import java.awt.GridLayout;

import javax.swing.JLabel;

public class GameMap extends JLabel{
    LandNode[][] lands;
    
    

    GameMap(){
        lands = new LandNode[5][5];

        this.setBounds(0,0,500,500);
        this.setLayout(new GridLayout(5,5, 1, 1));
        this.setBackground(Color.GREEN);
        this.setOpaque(true);

        // --- initialize map ---
        for(int ix = 0; ix < 5; ix++){
            for(int iy = 0; iy < 5; iy++){
                lands[ix][iy] = new LandNode();
                lands[ix][iy].setBackground(Color.gray);
                lands[ix][iy].setOpaque(true);
                this.add(lands[ix][iy]);

            }
        }

       

        // --- set adjacency ---
        for(int ix = 0; ix < 5; ix++){
            for(int iy = 0; iy < 5; iy++){
                // --- top left ---
                if(ix-1>0 && iy-1>0){
                    lands[ix][iy].adjacent[0][0] = lands[ix-1][iy-1];
                }
                // --- top middle ---
                if(iy-1>0){
                    lands[ix][iy].adjacent[1][0] = lands[ix][iy-1];
                }
                // --- top right ---
                if(ix+1<5 && iy-1>0){
                    lands[ix][iy].adjacent[2][0] = lands[ix+1][iy-1];
                }
                // --- middle left ---
                if(ix-1>0){
                    lands[ix][iy].adjacent[0][1] = lands[ix-1][iy];
                }
                // --- middle right ---
                if(ix+1<5){
                    lands[ix][iy].adjacent[2][1] = lands[ix+1][iy];
                }
                // --- bottom left ---
                if(ix-1>0 && iy+1<5){
                    lands[ix][iy].adjacent[0][2] = lands[ix-1][iy+1];
                }
                // --- bottom middle ---
                if(iy+1<5){
                    lands[ix][iy].adjacent[1][2] = lands[ix][iy+1];
                }
                // --- bottom right ---
                if(ix+1<5 && iy+1<5){
                    lands[ix][iy].adjacent[2][2] = lands[ix+1][iy+1];
                }
                
            }
        }
        


    }

    public void gameUpdate(){
        System.out.println("Game Update Start");
        for(int ix = 0; ix < 5; ix++){
            for(int iy = 0; iy < 5; iy++){
                lands[ix][iy].waterUpdateStore();
            }
        }
        for(int ix = 0; ix < 5; ix++){
            for(int iy = 0; iy < 5; iy++){
                lands[ix][iy].waterUpdateRelease();
            }
        }
        System.out.println("Game Update End");

    }

    
}
