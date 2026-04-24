package com.csa.smartcampus.resources;

import com.csa.smartcampus.models.SensorReading;
import com.csa.smartcampus.services.SensorService;
import java.net.URI;
import java.util.List;
import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Produces;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.UriInfo;

// Sub resource class for the sensor readings
public class SensorReadingResource {

    private final String sensorId;
    private final SensorService sensorService = new SensorService();

    public SensorReadingResource(String sensorId) {
        this.sensorId = sensorId;
    }

    // See readings of a sensor
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<SensorReading> getReadings() {
        return sensorService.getReadings(sensorId);
    }

    // Set readings of a sensor
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response addReading(SensorReading reading, @Context UriInfo uriInfo) {
        SensorReading info = sensorService.processNewReading(sensorId, reading);
        URI newReadingUri = uriInfo.getAbsolutePathBuilder().path(info.getId()).build();
        return Response.created(newReadingUri).entity(info).build();
    }
}
