/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.dropnumbergame;

/**
 *
 * @author Sara
 */
public class SaraIbrahimNode <T extends Number>{
    
    T value;
    int row;
    int col;
    
    SaraIbrahimNode<T> next;  
    SaraIbrahimNode<T> up;
    SaraIbrahimNode<T> down;
    SaraIbrahimNode<T> right;
    SaraIbrahimNode<T> left;

    
    public SaraIbrahimNode(int row, int col, T value){
        this.row=row;
        this.col=col;
        this.value=value;
        
        this.next=null;
        this.up=null;
        this.down=null;
        this.right=null;
        this.left=null;
    }
            
}
