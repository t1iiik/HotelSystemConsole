/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hotel;

/**
 *
 * @author LENOVO
 */
public class Room {
  
    private int roomNumber;
    private boolean isAvailble;
    private double price;
    private String type;
    private String bookedBy;
    
    
    public Room(int roomNumber, double price, String type){
    this.roomNumber = roomNumber;
    this.price = price;
    this.type = type;
    this.isAvailble = true;
    this.bookedBy = null;
    }
    
    public int getRoomNumber(){
    return roomNumber;
    }
    
    public double getPrice(){
    return price;
    }
    
    public String getType(){
    return type;
    }
    
    public boolean isAvailble(){
    return isAvailble;
    }
    
    public void setAvailble(boolean Availble){
    isAvailble = Availble;
    }
    
    
    public String getBookedBy(){
    return bookedBy;
    }
    
    public void setBookedBy(String bookedBy){
    this.bookedBy = bookedBy;
    }
    
}
