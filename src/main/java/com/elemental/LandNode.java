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
    public JLabel waterL, earthL, forestL;
    public FlowDirection flow;

    LandNode(){
        adjacent = new FlowDirection[9];
        this.setLayout(new GridLayout(3,1));

        this.setSize(new Dimension(10,10));

        water = (int)(10 * Math.random());
        earth = (int)(10 * Math.random());
        forest = (int)(10 * Math.random());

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
        this.water -= (int)(input.hightDif*3/4);
        input.node.water += (int)(input.hightDif*3/4);
        this.waterL.setText("Water: " + this.water);
        input.node.waterL.setText("Water: " + input.node.water);
        System.out.println(this.water);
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
                    total += (this.earth+this.water)-(adjacent[ix].node.earth+adjacent[ix].node.water); 
                    adjacent[ix].hightDif = (this.earth+this.water)-(adjacent[ix].node.earth+adjacent[ix].node.water);   
                }
            }

        }

        for(int ix = 0; ix < 9; ix++){
            
            if(adjacent[ix] != null){
                if(0 < (this.earth + this.water)-(adjacent[ix].node.earth + adjacent[ix].node.water)){
                    adjacent[ix].weight = adjacent[ix].hightDif/total;   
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
                this.giveWater(temp);
            }
        }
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
