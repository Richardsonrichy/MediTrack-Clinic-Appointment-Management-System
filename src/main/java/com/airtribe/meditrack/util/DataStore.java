package com.airtribe.meditrack.util;

import java.util.*;

public class DataStore<T> {

    // 🔹 Fast lookup storage (ID → Object)
    private final Map<Integer, T> dataMap = new HashMap<>();

    // 🔹 Ordered view (for iteration)
    private final List<T> dataList = new ArrayList<>();

    // ---------------- CREATE ----------------
    public void add(int id, T item) {
        dataMap.put(id, item);
        dataList.add(item);
    }

    // Backward-compatible method (keeps existing code working)
    public void add(T item) {
        dataList.add(item);
    }

    // ---------------- READ ----------------
    public T getById(int id) {
        return dataMap.get(id);
    }

    public List<T> getAll() {
        return dataList;
    }

    // ---------------- DELETE ----------------
    public void removeById(int id) {
        T item = dataMap.remove(id);
        if (item != null) {
            dataList.remove(item);
        }
    }

    // ---------------- UTILITY ----------------
    public int size() {
        return dataList.size();
    }
}

