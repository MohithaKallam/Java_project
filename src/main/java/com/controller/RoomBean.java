package com.controller;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.RequestScoped;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletRequest;

@ManagedBean(name = "roomBean")
@RequestScoped
public class RoomBean {

    private List<Room> rooms;
    private Room selectedRoom;

    @PostConstruct
    public void init() {
        rooms = new ArrayList<>();
        rooms.add(new Room("Classic Room", "A cozy room with modern amenities, perfect for a relaxing stay.", 2500.00, "https://images.pexels.com/photos/271624/pexels-photo-271624.jpeg?auto=compress&cs=tinysrgb&w=600"));
        rooms.add(new Room("Deluxe Room", "Spacious and elegantly designed room with a beautiful view of the city.", 3000.00, "https://images.pexels.com/photos/271618/pexels-photo-271618.jpeg?auto=compress&cs=tinysrgb&w=600"));
        rooms.add(new Room("Suite Room", "Luxurious suite with a separate living area and enhanced features.", 4000.00, "https://images.pexels.com/photos/1743229/pexels-photo-1743229.jpeg?auto=compress&cs=tinysrgb&w=600"));
        rooms.add(new Room("Penthouse Room", "Top-floor room offering panoramic views and high-end amenities.", 4000.00, "https://images.pexels.com/photos/1743231/pexels-photo-1743231.jpeg?auto=compress&cs=tinysrgb&w=600"));
        rooms.add(new Room("Family Room", "Large room designed for families with additional space and comfort.", 4500.00, "https://images.pexels.com/photos/210265/pexels-photo-210265.jpeg?auto=compress&cs=tinysrgb&w=600"));
        rooms.add(new Room("Garden View Room", "A charming room with direct access to the hotel's garden, offering a serene ambiance.", 5000.00, "https://images.pexels.com/photos/1457842/pexels-photo-1457842.jpeg?auto=compress&cs=tinysrgb&w=600"));
        rooms.add(new Room("Ocean View Room", "Room with stunning ocean views and premium amenities for an unforgettable stay.", 4500.00, "https://images.pexels.com/photos/3659683/pexels-photo-3659683.jpeg?auto=compress&cs=tinysrgb&w=600"));
        rooms.add(new Room("Mountain Room", "Cozy room with a balcony overlooking majestic mountain scenery.", 6000.00, "https://images.pexels.com/photos/3201763/pexels-photo-3201763.jpeg?auto=compress&cs=tinysrgb&w=600"));
        rooms.add(new Room("Historical Suite", "Elegantly decorated suite with a historical theme and luxurious touches.", 7500.00, "https://images.pexels.com/photos/3634741/pexels-photo-3634741.jpeg?auto=compress&cs=tinysrgb&w=600"));
        rooms.add(new Room("Penthouse Suite", "A top-floor suite with unparalleled luxury, including a master bedroom with a king-sized bed, a private rooftop terrace, a personal butler service, and panoramic city views.", 10500.00, "https://images.pexels.com/photos/1001965/pexels-photo-1001965.jpeg?auto=compress&cs=tinysrgb&w=600"));
    }

    public List<Room> getRooms() {
        return rooms;
    }

    public void setRooms(List<Room> rooms) {
        this.rooms = rooms;
    }

    public Room getSelectedRoom() {
        if (selectedRoom == null) {
            FacesContext facesContext = FacesContext.getCurrentInstance();
            HttpServletRequest request = (HttpServletRequest) facesContext.getExternalContext().getRequest();
            String roomName = request.getParameter("roomName");
            if (roomName != null) {
                for (Room room : rooms) {
                    if (room.getName().equals(roomName)) {
                        selectedRoom = room;
                        break;
                    }
                }
            }
        }
        return selectedRoom;
    }

    public void setSelectedRoom(Room selectedRoom) {
        this.selectedRoom = selectedRoom;
    }

    public void bookRoom() {
        // Implement booking logic
        FacesContext.getCurrentInstance().addMessage(null, new javax.faces.application.FacesMessage("Room booked successfully!"));
    }
}
