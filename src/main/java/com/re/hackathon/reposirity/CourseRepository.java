package com.re.hackathon.reposirity;

import com.re.hackathon.model.Course;

import java.util.ArrayList;
import java.util.List;

public class CourseRepository {
    private final List<Course> courseList = new ArrayList<>();
    private static Long currentId = 1L;

    public List<Course> findAll() {
        return courseList;
    }

    public Course findById(Long id) {
        return courseList.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public void save(Course course) {
        course.setId(currentId++);
        courseList.add(course);
    }

    public void update(Course course) {
        Course old = findById(course.getId());

        if (old.getId() != null) {
            old.setCourseName(course.getCourseName());
            old.setInstructor(course.getInstructor());
            old.setDuration(course.getDuration());
            old.setThumbnail(course.getThumbnail());
        }
    }

    public void delete(Long id) {
        courseList.removeIf(c -> c.getId().equals(id));
    }

    public List<Course> search(String keyword) {

        if (keyword == null || keyword.trim().isEmpty()) {
            return courseList;
        }

        return courseList.stream()
                .filter(c -> c.getCourseName().toLowerCase().contains(keyword.toLowerCase()))
                .toList();
    }
}
