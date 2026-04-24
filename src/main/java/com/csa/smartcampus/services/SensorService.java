package com.csa.smartcampus.services;

import com.csa.smartcampus.dao.Database;
import com.csa.smartcampus.dao.GenericDAO;
import com.csa.smartcampus.exceptions.LinkedResourceNotFoundException;
import com.csa.smartcampus.exceptions.NotFoundException;
import com.csa.smartcampus.exceptions.SensorUnavailableException;
import com.csa.smartcampus.models.Room;
import com.csa.smartcampus.models.Sensor;
import com.csa.smartcampus.models.SensorReading;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

// Handles business logic of the requests and responses of sensors
public class SensorService {

    private final GenericDAO<Sensor> sensorDao = new GenericDAO<>(Database.sensors);
    private final GenericDAO<Room> roomDao = new GenericDAO<>(Database.rooms);

    public List<Sensor> getAllSensors(String type) {
        Collection<Sensor> all = sensorDao.findAll();
        if (type == null || type.isEmpty()) {
            return new ArrayList<>(all);
        }
        List<Sensor> filtered = new ArrayList<>();
        for (Sensor s : all) {
            if (type.equalsIgnoreCase(s.getType())) {
                filtered.add(s);
            }
        }
        return filtered;
    }

    // see a sensor by id
    public Sensor getSensorById(String sensorId) {
        Sensor sensor = sensorDao.findById(sensorId);
        if (sensor == null) {
            throw new NotFoundException("Sensor with ID " + sensorId + " not found.");
        }
        return sensor;
    }

    // register a sensor
    public Sensor registerSensor(Sensor sensor) {
        Room room = roomDao.findById(sensor.getRoomId());
        if (room == null) {
            throw new LinkedResourceNotFoundException(
                "Room with ID " + sensor.getRoomId() + " does not exist. Cannot register sensor."
            );
        }
        sensorDao.add(sensor);
        room.getSensorIds().add(sensor.getId());
        if (!Database.readings.containsKey(sensor.getId())) {
            Database.readings.put(sensor.getId(), new ArrayList<>());
        }
        return sensor;
    }

    // get sensor readings
    public List<SensorReading> getReadings(String sensorId) {
        if (!sensorDao.exists(sensorId)) {
            throw new NotFoundException("Sensor with ID " + sensorId + " not found.");
        }
        List<SensorReading> list = Database.readings.get(sensorId);
        return list != null ? list : new ArrayList<>();
    }

    // add sensor readings
    public SensorReading processNewReading(String sensorId, SensorReading reading) {
        Sensor sensor = sensorDao.findById(sensorId);
        if (sensor == null) {
            throw new NotFoundException("Sensor with ID " + sensorId + " not found.");
        }
        if ("MAINTENANCE".equalsIgnoreCase(sensor.getStatus())) {
            throw new SensorUnavailableException(
                "Sensor " + sensorId + " is currently under MAINTENANCE and cannot accept new readings."
            );
        }
        reading.setId(java.util.UUID.randomUUID().toString());
        reading.setTimestamp(System.currentTimeMillis());
        Database.readings.computeIfAbsent(sensorId, k -> new ArrayList<>()).add(reading);
        sensor.setCurrentValue(reading.getValue());
        return reading;
    }
}
