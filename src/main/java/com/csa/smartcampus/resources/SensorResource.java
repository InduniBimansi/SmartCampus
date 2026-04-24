package com.csa.smartcampus.resources;

import com.csa.smartcampus.models.Sensor;
import com.csa.smartcampus.services.SensorService;
import java.net.URI;
import java.util.List;
import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.UriInfo;

@Path("/sensors")
public class SensorResource {

    private final SensorService sensorService = new SensorService();

    // See all the sensors
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Sensor> getAllSensors(@QueryParam("type") String type) {
        return sensorService.getAllSensors(type);
    }

    // See specific sensor information
    @GET
    @Path("/{sensorId}")
    @Produces(MediaType.APPLICATION_JSON)
    public Sensor getSensorById(@PathParam("sensorId") String sensorId) {
        return sensorService.getSensorById(sensorId);
    }

    // Add a new sensor
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response addSensor(Sensor sensor, @Context UriInfo uriInfo) {
        Sensor s = sensorService.registerSensor(sensor);
        URI newSensorUri = uriInfo.getAbsolutePathBuilder().path(s.getId()).build();
        return Response.created(newSensorUri).entity(s).build();
    }

    // Directed into a sub resource to see sensor readings
    @Path("/{sensorId}/readings")
    public SensorReadingResource getReadingsResource(@PathParam("sensorId") String sensorId) {
        return new SensorReadingResource(sensorId);
    }
}
