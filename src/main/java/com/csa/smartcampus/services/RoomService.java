package com.csa.smartcampus.services;

import com.csa.smartcampus.dao.Database;
import com.csa.smartcampus.dao.GenericDAO;
import com.csa.smartcampus.exceptions.NotFoundException;
import com.csa.smartcampus.exceptions.RoomNotEmptyException;
import com.csa.smartcampus.models.Room;
import java.util.Collection;

// Handles business logic of the requests and responses of rooms
public class RoomService {
    
    private final GenericDAO<Room> roomDao = new GenericDAO<>(Database.rooms);
    
    public Collection<Room> getAllRooms() {
        return roomDao.findAll();
    }
    
    public Room createRoom(Room room) {
        roomDao.add(room);
        return room;
    }
    
    public Room getRoomById(String roomId) {
        Room room = roomDao.findById(roomId);
        if (room == null) {
            throw new NotFoundException("Room with ID " + roomId + " not found.");
        }
        return room;
    }
    
    public void deleteRoom(String roomId) {
        Room room = roomDao.findById(roomId);
        if (room == null) {
            throw new NotFoundException("Room with ID " + roomId + " not found.");
        }
        if (!room.getSensorIds().isEmpty()) {
            throw new RoomNotEmptyException(
                "Room " + roomId + " cannot be deleted. There are sensors assigned to it."
            );
        }
        roomDao.remove(roomId);
    }
}
