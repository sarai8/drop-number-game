/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.dropnumbergame;

/**
 *
 * @author Sara
 */
public class SaraIbrahimMultiLinkedList <T extends Number>{
    
    private SaraIbrahimNode<T> head;
    
    private final int ROW=7;
    private final int COL=5;
    
    public SaraIbrahimMultiLinkedList(){
        head=null;
    }
    
    
    public void insertNode(SaraIbrahimNode<T> newNode){
        if(head==null){
            head=newNode;
        }else{
            SaraIbrahimNode<T> temp=head;
            while (temp.next!=null) {                
                temp=temp.next;
            }
            temp.next=newNode;
        }
    }
    
    
    public SaraIbrahimNode<T> findNode(int row,int col){
        SaraIbrahimNode<T> temp=head;
        
        while(temp!=null){
            if(temp.row==row && temp.col==col){
                return temp;
            }
            temp=temp.next;
        }
        return null;
    }
    
    public void printBoard(){
        for(int i=0; i<ROW; i++){
            for(int j=0; j<COL; j++){
                SaraIbrahimNode<T> current=findNode(i, j);
                
                if (current !=null) {
                    System.out.print(current.value+"\t");
                }else{
                    System.out.print(".\t");
                }
            }
            System.out.println();
        }
    }
    
    
    public int findAvailableRow(int col){
        for(int i=ROW-1; i>=0; i--){
            if(findNode(i, col)==null){
                return i;
            }
        }
        return -1;
    }
    
    
    public void dropTile(int col, T value){
        int row=findAvailableRow(col);
        
        if(row==-1){
            System.out.println("This column is full");
            return;
        }
        
        SaraIbrahimNode<T> newNode=new SaraIbrahimNode<>(row,col,value);
        insertNode(newNode);
        updateLinks();
        //checkMerge(col);
    }
    
    
    public void updateLinks(){
        SaraIbrahimNode<T> current=head;
        
        while(current !=null){
            current.up=null;
            current.down=null;
            current.left=null;
            current.right=null;
            

            SaraIbrahimNode<T> temp=head;
            
            while(temp!=null){
                if(temp !=current){

                    if(temp.col==current.col && temp.row < current.row){
                        if(current.up==null || temp.row>current.up.row){
                            current.up=temp;
                        }
                    }
                    
                    if(temp.col==current.col && temp.row > current.row){
                        if(current.down==null || temp.row < current.down.row){
                            current.down=temp;
                        }
                    }
                    
                    if(temp.row==current.row && temp.col < current.col){
                        if(current.left==null || temp.col> current.left.col){
                            current.left= temp;
                        }
                    }
                    
                    if(temp.row==current.row && temp.col> current.col){
                        if(current.right==null || temp.col < current.right.col){
                            current.right=temp;
                        }
                    }  
                    
                }
                temp=temp.next;
            }
            current=current.next;
        }
    }
    
    
    
    public void removeNode(SaraIbrahimNode<T> target){
        if(head==null){
            return;
        }
        
        if(head==target){
            head =head.next;
            return;
        }
        
        SaraIbrahimNode<T> temp=head;
        
        while(temp.next !=null){
            if(temp.next==target){
                temp.next=temp.next.next;
                return;
            }
            temp=temp.next;
        }
    }
    
    
    public void mergeNodes(SaraIbrahimNode<T> upperNode, SaraIbrahimNode<T> lowerNode){
        int newValue= lowerNode.value.intValue()*2; 
        
        lowerNode.value=(T)Integer.valueOf(newValue);
        removeNode(upperNode);
        updateLinks();
    }
    
    
    
    public void checkMerge(int col){
        boolean sameNumberFound=true;
        
        while(sameNumberFound){
            sameNumberFound=false;
            
            for(int i=ROW-1;i>0;i--){
                SaraIbrahimNode<T> lowerNode=findNode(i, col);
                SaraIbrahimNode<T> upperNode=findNode(i-1, col);
                
                if(lowerNode==null || upperNode==null){
                    continue;
                }

                 if(lowerNode.value.intValue()==upperNode.value.intValue()){
                     mergeNodes(upperNode, lowerNode);
                     sameNumberFound=true;
                     break;
                 }
                
            }   
        }   
    }    
}
