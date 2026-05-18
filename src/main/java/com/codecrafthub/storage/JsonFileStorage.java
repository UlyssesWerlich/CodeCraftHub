package com.codecrafthub.storage;

import com.codecrafthub.exception.StorageException;
import com.codecrafthub.model.Course;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Component
public class JsonFileStorage {
    private static final String DATA_FILE_PATH = "data/courses.json";
    private final ObjectMapper objectMapper;

    public JsonFileStorage() {
        this.objectMapper = new ObjectMapper();
        this.objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
        this.objectMapper.findAndRegisterModules();
    }

    /**
     * Loads all courses from the JSON file.
     * @return List of courses
     * @throws StorageException if file cannot be read or parsed
     */
    public List<Course> loadCourses() {
        File file = new File(DATA_FILE_PATH);
        if (!file.exists()) {
            createDataDirectory();
            saveCourses(new ArrayList<>());
            return new ArrayList<>();
        }

        try {
            return objectMapper.readValue(file, new TypeReference<List<Course>>() {});
        } catch (IOException e) {
            throw new StorageException("Failed to load courses from JSON file: " + DATA_FILE_PATH, e);
        }
    }

    /**
     * Saves all courses to the JSON file.
     * @param courses List of courses to save
     * @throws StorageException if file cannot be written
     */
    public void saveCourses(List<Course> courses) {
        try {
            File file = new File(DATA_FILE_PATH);
            objectMapper.writeValue(file, courses);
        } catch (IOException e) {
            throw new StorageException("Failed to save courses to JSON file: " + DATA_FILE_PATH, e);
        }
    }

    /**
     * Creates the data directory if it doesn't exist.
     */
    private void createDataDirectory() {
        File dataDir = new File("data");
        if (!dataDir.exists()) {
            if (!dataDir.mkdirs()) {
                throw new StorageException("Failed to create data directory");
            }
        }
    }
}
