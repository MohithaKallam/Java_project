package com.controller;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import java.util.ArrayList;
import java.util.List;

@ManagedBean(name = "adminBean")
@SessionScoped
public class AdminBean {

    private List<Room> rooms;
    private List<Booking> bookings;

    public AdminBean() {
        // Initialize with sample data or load from a database
        rooms = new ArrayList<>();
        bookings = new ArrayList<>();

        // Sample data for rooms
        rooms.add(new Room("Classic Room", "A cozy room with all the basic amenities, perfect for a comfortable stay with a queen-sized bed and a beautiful city view.", 2500.00, "https://images.pexels.com/photos/271618/pexels-photo-271618.jpeg?auto=compress&cs=tinysrgb&w=600"));
        rooms.add(new Room("Superior Room", "A spacious room with elegant decor, offering a king-sized bed, a relaxing seating area, and modern amenities.",3500.00 , "https://images.pexels.com/photos/271624/pexels-photo-271624.jpeg?auto=compress&cs=tinysrgb&w=600"));
        rooms.add(new Room("Family Room", "A large room ideal for families, featuring two queen-sized beds, a living area, and a kitchenette for convenience.",4000.00, "https://images.pexels.com/photos/1743229/pexels-photo-1743229.jpeg?auto=compress&cs=tinysrgb&w=600"));
        rooms.add(new Room("Deluxe Room", "A luxurious room with contemporary design, boasting a king-sized bed, a private balcony, and a stunning ocean view.", 4000.00, "https://images.pexels.com/photos/1743231/pexels-photo-1743231.jpeg?auto=compress&cs=tinysrgb&w=600"));
        rooms.add(new Room("Suite", "An expansive suite with separate living and sleeping areas, offering a king-sized bed, a kitchenette, and a luxurious bathroom with a jacuzzi.",6000.00, "https://images.pexels.com/photos/210265/pexels-photo-210265.jpeg?auto=compress&cs=tinysrgb&w=600"));
        rooms.add(new Room("Executive Room", "A sophisticated room designed for business travelers, featuring a king-sized bed, a work desk, and high-speed internet access.",7000.00, "https://images.pexels.com/photos/1457842/pexels-photo-1457842.jpeg?auto=compress&cs=tinysrgb&w=600"));
        rooms.add(new Room("Presidential Suite", "An opulent suite with lavish decor, including a master bedroom with a king-sized bed, a living room, a dining area, and a private terrace with panoramic views.", 3000.00, "https://images.pexels.com/photos/3659683/pexels-photo-3659683.jpeg?auto=compress&cs=tinysrgb&w=600"));
        rooms.add(new Room("Artisan Loft", "A uniquely designed loft that blends modern and rustic elements, featuring a king-sized bed, a spacious living area, and curated artwork from local artists.", 4500.00, "https://images.pexels.com/photos/3201763/pexels-photo-3201763.jpeg?auto=compress&cs=tinysrgb&w=600"));
        rooms.add(new Room("Garden Room", "A charming room with direct access to the hotel's garden, offering a king-sized bed, a cozy seating area, and a tranquil ambiance.", 4700.00, "https://images.pexels.com/photos/3634741/pexels-photo-3634741.jpeg?auto=compress&cs=tinysrgb&w=600"));
        rooms.add(new Room("Penthouse Suite", "A top-floor suite with unparalleled luxury, including a master bedroom with a king-sized bed, a private rooftop terrace, a personal butler service, and panoramic city views.",10500.00, "https://images.pexels.com/photos/1001965/pexels-photo-1001965.jpeg?auto=compress&cs=tinysrgb&w=600"));
  
        // Sample data for bookings
        bookings.add(new Booking("John Doe", "Classic Room", "2024-08-01", "2024-08-05"));
    }

    public List<Room> getRooms() {
        return rooms;
    }

    public void setRooms(List<Room> rooms) {
        this.rooms = rooms;
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }

    public void editRoom(Room room) {
        // Implement editing logic
    }

    public void deleteRoom(Room room) {
        rooms.remove(room);
    }

    // Additional methods for adding rooms and bookings can be added here
}
