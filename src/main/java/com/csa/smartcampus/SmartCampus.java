package com.csa.smartcampus;

import com.csa.smartcampus.exceptions.GeneralExceptionMapper;
import com.csa.smartcampus.exceptions.LinkedResourceNotFoundExceptionMapper;
import com.csa.smartcampus.exceptions.NotFoundExceptionMapper;
import com.csa.smartcampus.exceptions.RoomNotEmptyExceptionMapper;
import com.csa.smartcampus.exceptions.SensorUnavailableExceptionMapper;
import com.csa.smartcampus.filters.LoggingFilter;
import com.csa.smartcampus.resources.DiscoveryResource;
import com.csa.smartcampus.resources.RoomResource;
import com.csa.smartcampus.resources.SensorResource;
import java.util.HashSet;
import java.util.Set;
import javax.ws.rs.ApplicationPath;
import javax.ws.rs.core.Application;

// Main access point which locates resources, exceptions and logging filter
@ApplicationPath("/api/v1")
public class SmartCampus extends Application {
    @Override
    public Set<Class<?>> getClasses() {
        Set<Class<?>> classes = new HashSet<>();
        classes.add(DiscoveryResource.class);
        classes.add(RoomResource.class);
        classes.add(SensorResource.class);
        classes.add(NotFoundExceptionMapper.class);
        classes.add(RoomNotEmptyExceptionMapper.class);
        classes.add(LinkedResourceNotFoundExceptionMapper.class);
        classes.add(SensorUnavailableExceptionMapper.class);
        classes.add(GeneralExceptionMapper.class);
        classes.add(LoggingFilter.class);
        return classes;
    }
}
