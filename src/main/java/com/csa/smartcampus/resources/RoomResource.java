package com.csa.smartcampus.resources;

import com.csa.smartcampus.models.Room;
import com.csa.smartcampus.services.RoomService;
import java.net.URI;
import java.util.Collection;
import javax.ws.rs.Consumes;
import javax.ws.rs.DELETE;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.UriInfo;

@Path("/rooms")
public class RoomResource {
    private final RoomService roomService = new RoomService();
    
    // See all rooms
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Collection<Room> getAllRooms() {
        return roomService.getAllRooms();
    }
    
    // Add new room
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response createRoom(Room room, @Context UriInfo uriInfo) {
        Room newRoom = roomService.createRoom(room);
        URI newRoomUri = uriInfo.getAbsolutePathBuilder().path(newRoom.getId()).build();
        return Response.created(newRoomUri).entity(newRoom).build();
    }
    
    // See specific room information
    @GET
    @Path("/{roomId}")
    @Produces(MediaType.APPLICATION_JSON)
    public Room getRoomById(@PathParam("roomId") String roomId) {
        return roomService.getRoomById(roomId);
    }

    // Remove an existing room
    @DELETE
    @Path("/{roomId}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response deleteRoom(@PathParam("roomId") String roomId) {
        roomService.deleteRoom(roomId);
        return Response.ok().build();
    }
}