package com.elemental;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;


import javax.swing.JLabel;

public class LandNode extends JLabel implements MouseListener{
    public FlowDirection[] adjacent;
    public int water, fire, earth, forest, wind;
    public JLabel waterL, earthL, forestL, nameL;
    public String name;

    LandNode(String inp){
        name = inp;

        adjacent = new FlowDirection[9];
        this.setLayout(new GridLayout(4,1));

        this.setSize(new Dimension(10,10));

        water = (int)(100 * Math.random());
        earth = (int)(100 * Math.random());
        forest = (int)(10 * Math.random());


        // --- name label ---
        nameL = new JLabel();
        nameL.setText(name);

        // --- initialize element labels ---
            // --- water ---
            waterL = new JLabel();
            waterL.setText("Water: " + water);
            waterL.setForeground(Color.blue);
            // --- earth ---
            earthL = new JLabel();
            earthL.setText("Earth: " + earth);
            earthL.setForeground(new Color(141,111,100));
            // --- forest ---
            forestL = new JLabel();
            forestL.setText("Forest: "+ forest);
            forestL.setForeground(Color.GREEN);

        // --- add components to node ---
        this.add(nameL);
        this.add(waterL);
        this.add(earthL);
        this.add(forestL);
    }

    /*
     * Author:  Marcy
     * Date:    September 24th, 2025
     * Disc.:   Subtracts water from this node to give to inputed node
     * Return:  None
     */
    public void giveWater(FlowDirection input){
        int givenWater;
        if(input.hightDif*input.weight > this.water){
            givenWater = this.water;
        }
        else{
            givenWater = (int)(input.hightDif*input.weight);
        }
        this.water -= givenWater;
        input.node.water += givenWater;
        this.waterL.setText("Water: " + this.water);
        input.node.waterL.setText("Water: " + input.node.water);
    }

    /*
     * Author:  Marcy
     * Date:    September 23rd, 2025
     * Disc.:   Checks adjacent nodes to find the max difference in the earth
     *          values 
     * Return:  FlowDirection object that has the maximum difference in earth values
     *          null if only negative differences
     */
    public void checkAdjacent(){
        int total = 0;
        for(int ix = 0; ix < 9; ix++){
            
            if(adjacent[ix] != null){
                if(0 < (this.earth + this.water)-(adjacent[ix].node.earth + adjacent[ix].node.water)){
                    adjacent[ix].hightDif = (this.earth+this.water)-(adjacent[ix].node.earth+adjacent[ix].node.water); 
                    total += (this.earth+this.water)-(adjacent[ix].node.earth+adjacent[ix].node.water);   
                }
                else{
                    adjacent[ix].hightDif = 0;
                }
            }

        }

        if(total != 0){
            for(FlowDirection flow: adjacent){
                if(flow != null){
                    flow.weight = (double)flow.hightDif/total;
                }
            }
        }

    }

    /*
     * Author:  Marcy
     * Date:    September 24th, 2025
     * Disc.:   Calls this node to update itself based 
     *          on difference in hight compared to adjacent nodes
     * Returns: None
     */
    public void waterUpdate(){
        for(FlowDirection temp: adjacent){
            if(temp!=null){
                System.out.println(temp.node.name);
                if(temp.hightDif > 0){
                    this.giveWater(temp);
                }
            }
        }
    }

    public void addAdjacent(LandNode node, int position){
        if(adjacent[position] == null){
            adjacent[position] = new FlowDirection();
        }
        adjacent[position].node = node;
    }
    @Override
    public void mouseClicked(MouseEvent e) {
       
    }

    @Override
    public void mousePressed(MouseEvent e) {

    }

    @Override
    public void mouseReleased(MouseEvent e) {
    
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        
    }

    @Override
    public void mouseExited(MouseEvent e) {
        
    }


}
