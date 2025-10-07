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
                String temp;
                temp = "Position: ";
                temp += ((ix)*5+iy);
                lands[ix][iy] = new LandNode(temp);
                lands[ix][iy].setBackground(Color.gray);
                lands[ix][iy].setOpaque(true);
                this.add(lands[ix][iy]);

            }
        }

       

        // --- set adjacency ---
        for(int ix = 0; ix < 5; ix++){
            for(int iy = 0; iy < 5; iy++){
                // --- top left ---
                if(ix-1>=0 && iy-1>=0){
                    lands[ix][iy].addAdjacent(lands[ix-1][iy-1], 0);
                }
                // --- top middle ---
                if(iy-1>=0){
                    lands[ix][iy].addAdjacent(lands[ix][iy-1], 1);
                }
                // --- top right ---
                if(ix+1<5 && iy-1>=0){
                    lands[ix][iy].addAdjacent(lands[ix+1][iy-1], 2);
                }
                // --- middle left ---
                if(ix-1>=0){
                    lands[ix][iy].addAdjacent(lands[ix-1][iy], 3);                
                }
                // --- middle right ---
                if(ix+1<5){
                    lands[ix][iy].addAdjacent(lands[ix+1][iy], 4);
                }
                // --- bottom left ---
                if(ix-1>=0 && iy+1<5){
                    lands[ix][iy].addAdjacent(lands[ix-1][iy+1], 5);
                }
                // --- bottom middle ---
                if(iy+1<5){
                    lands[ix][iy].addAdjacent(lands[ix][iy+1], 6);
                }
                // --- bottom right ---
                if(ix+1<5 && iy+1<5){
                    lands[ix][iy].addAdjacent(lands[ix+1][iy+1], 7);
                }
                
            }
        }
        


    }

    public void gameUpdate(){
        System.out.println("Game Update Start");
        for(int ix = 0; ix < 5; ix++){
            for(int iy = 0; iy < 5; iy++){
                lands[ix][iy].checkAdjacent();
            }
        }
        for(int ix = 0; ix < 5; ix++){
            for(int iy = 0; iy < 5; iy++){
                System.out.println("\t" + lands[ix][iy].name);
                System.out.println("----------------------");
                lands[ix][iy].waterUpdate();
            }
        }
        System.out.println("Game Update End");

    }

    
}
