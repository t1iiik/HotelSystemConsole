/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hotel;

import java.util.ArrayList;
/**
 *
 * @author LENOVO
 */
public class Hotel {
    
    private ArrayList<Room> rooms;
    
    public Hotel(){
    rooms = new ArrayList<>();
    }
    
    public void addRoom(Room room){
    rooms.add(room);
    }
    
    public ArrayList<Room> getRooms(){
    return rooms;
    }
}
