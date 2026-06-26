/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package users;

import hotel.Hotel;
import hotel.Room;
/**
 *
 * @author LENOVO
 */
public class Admin extends User{
    
    public Admin(String name){
    super(name);
    }
    
    public void addRoom(Hotel hotel, Room room){
    hotel.addRoom(room);
    }
    
    
}
