package com.csa.smartcampus.dao;

import com.csa.smartcampus.models.BaseModel;
import java.util.Collection;
import java.util.Map;

// Common Data Access Object that share same methods
// T should be implemented from the BaseModel interface
public class GenericDAO<T extends BaseModel> {

    // Reference to data store
    private final Map<String, T> items;

    public GenericDAO(Map<String, T> items) {
        this.items = items;
    }

    // find an instance by id
    public T findById(String id) {
        return items.get(id);
    }

    // return all the instances
    public Collection<T> findAll() {
        return items.values();
    }

    // add an instance into the storage
    public void add(T entity) {
        items.put(entity.getId(), entity);
    }

    // remove an instance from the storage
    public void remove(String id) {
        items.remove(id);
    }

    // To check existence of an instance
    public boolean exists(String id) {
        return items.containsKey(id);
    }
}
