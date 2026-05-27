package com.session12_bai2.service;

import com.session12_bai2.model.Course;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CourseService {

    private static final Logger log = LoggerFactory.getLogger(CourseService.class);

    private final List<Course> courses = new ArrayList<>();
    private Long nextId = 1L;

    public List<Course> getAll() {
        return courses;
    }

    public Optional<Course> getById(Long id) {
        Optional<Course> result = courses.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst();

        if (result.isEmpty()) {
            log.warn("Khong tim thay course voi id: {}", id);
        }

        return result;
    }

    public Course create(Course course) {
        course.setId(nextId++);
        courses.add(course);
        log.info("Tao moi course thanh cong: id={}, ten={}", course.getId(), course.getCourseName());
        return course;
    }

    public Optional<Course> update(Long id, Course newData) {
        Optional<Course> existing = getById(id);

        if (existing.isEmpty()) {
            return Optional.empty();
        }

        Course course = existing.get();
        course.setCourseName(newData.getCourseName());
        course.setInstructor(newData.getInstructor());
        course.setDurationHours(newData.getDurationHours());
        course.setFee(newData.getFee());

        log.info("Cap nhat course thanh cong: id={}, ten={}", course.getId(), course.getCourseName());
        return Optional.of(course);
    }

    public boolean delete(Long id) {
        Optional<Course> existing = getById(id);

        if (existing.isEmpty()) {
            return false;
        }

        courses.remove(existing.get());
        return true;
    }
}
