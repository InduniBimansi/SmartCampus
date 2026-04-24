package com.csa.smartcampus.dao;

import com.csa.smartcampus.models.Room;
import com.csa.smartcampus.models.Sensor;
import com.csa.smartcampus.models.SensorReading;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Stores data
public class Database {
    public static final Map<String, Room> rooms = new HashMap<>();
    public static final Map<String, Sensor> sensors = new HashMap<>();
    public static final Map<String, List<SensorReading>> readings = new HashMap<>();

    static {
        Room r1 = new Room("001", "Library", 10);
        Room r2 = new Room("002", "Computer Lab", 10);
        rooms.put(r1.getId(), r1);
        rooms.put(r2.getId(), r2);

        Sensor s1 = new Sensor("T001", "Temperature", "ACTIVE", 22.5, "001");
        Sensor s9 = new Sensor("009", "Temperature", "MAINTENANCE", 0, "001");

        sensors.put(s1.getId(), s1);
        sensors.put(s9.getId(), s9);
        r1.getSensorIds().add(s1.getId());
        r1.getSensorIds().add(s9.getId());

        readings.put("T001", new ArrayList<>());
    }
}
