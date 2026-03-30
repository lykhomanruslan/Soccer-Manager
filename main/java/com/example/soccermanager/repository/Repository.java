package com.example.soccermanager.repository;

import com.example.soccermanager.model.SoccerEntity;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Repository<T extends SoccerEntity> {
    private final List<T> items = new ArrayList<>();

    public void add(T item) {
        if (item == null) {
            throw new IllegalArgumentException("Cannot add null item to repository.");
        }
        boolean duplicateExists = items.stream().anyMatch(existing -> existing.getId().equals(item.getId()));
        if (duplicateExists) {
            throw new IllegalArgumentException("Duplicate item id: " + item.getId());
        }
        items.add(item);
    }

    public void addAll(Collection<T> newItems) {
        if (newItems == null) {
            throw new IllegalArgumentException("Collection cannot be null.");
        }
        for (T item : newItems) {
            add(item);
        }
    }

    public List<T> getAll() {
        return new ArrayList<>(items);
    }

    public List<T> filter(Predicate<T> predicate) {
        if (predicate == null) {
            throw new IllegalArgumentException("Predicate cannot be null.");
        }
        return items.stream()
                .filter(predicate)
                .collect(Collectors.toList());
    }

    public List<T> sort(Comparator<T> comparator) {
        if (comparator == null) {
            throw new IllegalArgumentException("Comparator cannot be null.");
        }
        return items.stream()
                .sorted(comparator)
                .collect(Collectors.toList());
    }
}
