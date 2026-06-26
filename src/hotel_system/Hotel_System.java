/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hotel_system;

import hotel.Hotel;
import hotel.Room;
import users.Admin;
import users.User;


import java.util.*;
/**
 *
 * @author LENOVO
 */
public class Hotel_System {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        ArrayList<Room> bookedRooms = new ArrayList<>();
        ArrayList<Room> availableRooms = new ArrayList<>();
        
        Hotel hotel = new Hotel();
        Admin admin = new Admin("Admin User");
        
        admin.addRoom(hotel, new Room(203, 150," Single Bed"));
        admin.addRoom(hotel, new Room(204, 230," Double Bed"));
        admin.addRoom(hotel, new Room(210, 350," Luxury Suite"));
        
        boolean running = true;
        
        while(running){
            System.out.println("\n***** Welcome to Hotel Management System *****");
            System.out.println("1 - View Available Rooms.");
            System.out.println("2 - View Booked Rooms.");
            System.out.println("3 - Book a Room.");
            System.out.println("4 - Cancel Room Reservation.");
            System.out.println("5 - Exit /");
            System.out.println("Please select the required service ?");
            int choice = input.nextInt();
            input.nextLine();
            
            switch(choice){
                case 1:
                    System.out.println("\nAvailable Rooms is : ");
                    availableRooms.clear();
                    for (Room room : hotel.getRooms()){
                        if (room.isAvailble()){
                            availableRooms.add(room);
                        }
                    }
                    
                    if (availableRooms.isEmpty()){
                        System.out.println("There are no rooms available at the moment.");
                    } 
                    else{
                        for (Room room : availableRooms){
                            System.out.println("Room number : " + room.getRoomNumber() + " || Price : " + room.getPrice() + "$" + " || Features : " + room.getType());
                        }
                    }
                    break;
                  
                case 2:
                    System.out.println("\nThis service is available to the manager only.");
                    bookedRooms.clear();
                    System.out.println("Enter your username :");
                    String EnterUserName = input.nextLine();
                    
                    System.out.println("Enter the password :");
                    int EnterpassWord = input.nextInt();
                    
                    if (EnterUserName.equals("admin") && EnterpassWord == 12345) {
                    
                    
                    System.out.println("\nReserved rooms.");
                    availableRooms.clear();
                    for (Room room : hotel.getRooms()){
                        if (!room.isAvailble()){
                            bookedRooms.add(room);
                        }
                    }
                    
                    if (bookedRooms.isEmpty()){
                        System.out.println("There are no rooms booked now.");
                    }
                    else {
                        for (Room room : bookedRooms){
                            System.out.println("Room number : " + room.getRoomNumber() + " || Price : " + room.getPrice() + "$" + " || Features : " + room.getType() + " || *- This room is reservation for " + room.getBookedBy());
                        }
                    }
                }
                    else {
                        System.out.println("\nIt appears that you are not authrized to disclose rooms or the infromation is incorrect.");
                    }
                    break;
                    
                case 3:
                    System.out.print("\nEnter your name: ");
                    availableRooms.clear();
                    String userName = input.nextLine();
                    User user = new User(userName);
                    availableRooms.clear();
                    System.out.println("\nAvailable rooms:");
                    
                    availableRooms.clear();
                    for (Room room : hotel.getRooms()){
                        if (room.isAvailble()){
                            availableRooms.add(room);
                        }
                    }
                    
                    if (availableRooms.isEmpty()){
                        System.out.println("No rooms available for booking at the moment.");
                    }
                    else {
                        for (Room room : availableRooms){
                            System.out.println("Room number : " + room.getRoomNumber() + " || Price : " + room.getPrice() + "$" + " || Features : " + room.getType());
                        }
                    }
                    
                    System.out.print("\nEnter the room number you want to book: ");
                    int selectedRoomNumber = input.nextInt();
                    input.nextLine();
                    
                    Room roomReservation = null;
                    for (Room room : availableRooms){
                        if (room.getRoomNumber() == selectedRoomNumber){
                        roomReservation = room;
                        break;
                        }
                    }
                    
                    if (roomReservation != null){
                        roomReservation.setAvailble(false);
                        roomReservation.setBookedBy(user.getName());
                        System.out.println("\nRoom successfully booked for: " + user.getName());
                    }
                    else {
                        System.out.println("\nInvalid room number or room not available. Please try again.");
                    }
                    break;
                    
                case 4:
                    System.out.print("\nEnter the room number you wish to cancel :");
                    
                    int cancelRoomNumber = input.nextInt();
                    input.nextLine();
                    
                    
                    Room roomToCancel = null;
                    for (Room room : bookedRooms){
                        if (room.getRoomNumber() == cancelRoomNumber){
                            roomToCancel=room;
                            break;
                        }
                    }
                    
                    if (roomToCancel != null){
                        roomToCancel.setAvailble(true);
                        roomToCancel.setBookedBy(null);
                        System.out.println("\nYour room reservation has been successfully cancelled! Thank you.");
                    }
                    else {
                        System.out.println("\nMake sure the room number. It cannot be cancelled.");
                    }
                   
                    break;   
                   
                case 5:
                    running = false;
                    System.out.println("\nYou have logged out. Thank you for using the system.");
                    break;

                default:
                    System.out.println("\nTry again. Incorrect choice.");
                            
            
            }
        
        }
        
   }
}