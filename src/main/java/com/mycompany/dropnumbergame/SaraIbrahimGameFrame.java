/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.dropnumbergame;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;



/**
 *
 * @author Sara
 */
public class SaraIbrahimGameFrame extends JFrame{
    
    private SaraIbrahimMultiLinkedList<Integer> grid;
    
    private final int ROW=7;
    private final int COL=5;
    private final int CELL_SIZE= 80;
    
    private ArrayList<SaraIbrahimStep> steps;
    private int currentStepIndex=0;
    

    private int fallingCol;
    private int fallingValue;
    private int fallingY=0;
    private int targetRow;
    
    private boolean isFalling= false;
    
    private BoardPanel boardPanel;
    private Timer timer;
    
    private JLabel headerLabel;
    
    private JButton startButton;
    private JButton pauseButton;
    private JButton restartButton;
    
    private boolean isWaiting= false;
    private int waitingTicks=0;
    private final int WAIT_DURATION=3;
    
    public SaraIbrahimGameFrame(){
        grid=new SaraIbrahimMultiLinkedList<>();
        steps= new ArrayList<>();
        
        loadScenario();
        
        setTitle("Drop Number Game");
        setSize(COL *CELL_SIZE + 120, ROW *CELL_SIZE + 180);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        
        
        
        boardPanel =new BoardPanel();
        
        headerLabel=new JLabel("Drop Number Game Demo");
        headerLabel.setFont(new Font("Arial", Font.BOLD, 22));
        headerLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        setLayout(new BorderLayout());
        add(headerLabel , BorderLayout.NORTH);
        add(boardPanel, BorderLayout.CENTER);
        
        
        startButton=new JButton("Start");
        pauseButton=new JButton("Pause");
        restartButton=new JButton("Restart");
        
        JPanel buttonPanel= new JPanel();
        buttonPanel.add(startButton);
        buttonPanel.add(pauseButton);
        buttonPanel.add(restartButton);
        
        add(buttonPanel, BorderLayout.SOUTH);
        
        startButton.addActionListener(e -> {
           if(!timer.isRunning()){
               timer.start();
           } 
        });
        
        pauseButton.addActionListener(e -> {
            if(timer.isRunning()){
                timer.stop();
            }
        });
        
        restartButton.addActionListener(e -> restartDemo());
        
        timer=new Timer(80, e -> animateScenario());
        timer.start();
        
        setVisible(true);
        
        
    }
    
    private void loadScenario(){
        steps.add(new SaraIbrahimStep(0, 2));
        steps.add(new SaraIbrahimStep(3, 2));
        steps.add(new SaraIbrahimStep(1, 4));
        steps.add(new SaraIbrahimStep(2, 2));
        steps.add(new SaraIbrahimStep(4, 4));
        steps.add(new SaraIbrahimStep(1, 2));
        steps.add(new SaraIbrahimStep(4, 4));
        steps.add(new SaraIbrahimStep(0, 8));
        steps.add(new SaraIbrahimStep(0, 8));
        steps.add(new SaraIbrahimStep(1, 32));
        steps.add(new SaraIbrahimStep(2, 2));
        steps.add(new SaraIbrahimStep(2, 64));
        steps.add(new SaraIbrahimStep(3, 16));
        steps.add(new SaraIbrahimStep(1, 64));
        steps.add(new SaraIbrahimStep(2, 32));
        steps.add(new SaraIbrahimStep(0, 16));
        steps.add(new SaraIbrahimStep(4, 16));
        steps.add(new SaraIbrahimStep(2, 32));
        steps.add(new SaraIbrahimStep(1, 64));
        steps.add(new SaraIbrahimStep(3, 8));
        steps.add(new SaraIbrahimStep(3, 4));
        steps.add(new SaraIbrahimStep(3, 2));
        steps.add(new SaraIbrahimStep(3, 2));
        steps.add(new SaraIbrahimStep(1, 2));
        steps.add(new SaraIbrahimStep(2, 64));
        steps.add(new SaraIbrahimStep(2, 32));
        steps.add(new SaraIbrahimStep(2, 16));
        steps.add(new SaraIbrahimStep(2, 8));
        steps.add(new SaraIbrahimStep(2, 8));
        steps.add(new SaraIbrahimStep(1, 4));
        steps.add(new SaraIbrahimStep(1, 8));
        

        
        
    }
    
    private void animateScenario(){
        if(currentStepIndex >= steps.size()){
            headerLabel.setText("Game Over");
            timer.stop();
            
            JOptionPane.showMessageDialog(this, "No more moves left", "Game over",JOptionPane.INFORMATION_MESSAGE);
            
            return;
        }
        
        if(!isFalling && !isWaiting){
            SaraIbrahimStep currentStep= steps.get(currentStepIndex);
            
            fallingCol=currentStep.col;
            fallingValue=currentStep.value;
            targetRow=grid.findAvailableRow(fallingCol);
            fallingY=0;
            isFalling=true;
                    
        }else if(isFalling){
            int targetY=targetRow * CELL_SIZE +20;
            
            if(fallingY < targetY){
                fallingY +=20;
            }else{
                grid.dropTile(fallingCol, fallingValue);
                isFalling=false;
                //currentStepIndex++;
                isWaiting=true;
                waitingTicks=0;
            }
        }else if(isWaiting){
            waitingTicks++;
            
            if(waitingTicks >= WAIT_DURATION){
                grid.checkMerge(fallingCol);
                isWaiting=false;
                currentStepIndex++;
            }
        }
        
        
        boardPanel.repaint();
    }
    
    private void restartDemo(){
        timer.stop();
            
        grid=new SaraIbrahimMultiLinkedList<>();
        currentStepIndex=0;
        fallingY=0;
        isFalling=false;
            
            
            
        boardPanel.repaint();
        timer.start();
    }
    
    private Color tileColor(int value){
        switch(value){
            case 2: return new Color(255, 240, 200);
            case 4: return new Color(255, 220, 150);
            case 8: return new Color(255, 180, 100);
            case 16: return new Color(200, 230, 150);
            case 32: return new Color(140, 200, 120);
            case 64: return new Color(80, 170, 100);
            case 128: return new Color(60, 140, 90);
            case 256: return new Color(255, 120, 80);
            case 512: return new Color(230, 70, 70);
            default: return new Color(180, 50, 50);
        }
    }
    
    class BoardPanel extends JPanel{
        
        @Override
        protected void paintComponent(Graphics g){
            super.paintComponent(g);
            
            int startX=30;
            int startY=20;
            
            for(int i=0; i<ROW; i++){
                for(int j=0; j<COL; j++){
                    int x=startX +j *CELL_SIZE;
                    int y=startY+i *CELL_SIZE;
                    
                    g.setColor(Color.LIGHT_GRAY);
                    g.drawRect(x, y, CELL_SIZE, CELL_SIZE);
                    
                    SaraIbrahimNode<Integer> node=grid.findNode(i, j);
                    if(node != null){
                        drawTile(g, node.value,x,y);
                    }
                }         
            }
            
            if(isFalling){
                int x= startX+fallingCol*CELL_SIZE;
                int y= startY+fallingY;
                drawTile(g, fallingValue,x,y);
            }
        }
        
        
        private void drawTile(Graphics g, int value, int x, int y){
            g.setColor(tileColor(value));
            g.fillRoundRect(x+5, y+5, CELL_SIZE-10, CELL_SIZE-10, 20, 20);
            
            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            
            
            String text=String.valueOf(value);
            FontMetrics fm=g.getFontMetrics();
            int textX=x+(CELL_SIZE - fm.stringWidth(text)) /2;
            int textY=y+((CELL_SIZE - fm.getHeight())/2) + fm.getAscent();
            
            g.drawString(text, textX, textY);
        }
        
        

        
    }
 
}
