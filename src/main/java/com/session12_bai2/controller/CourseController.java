package com.session12_bai2.controller;

import com.session12_bai2.model.Course;
import com.session12_bai2.service.CourseService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private static final Logger log = LoggerFactory.getLogger(CourseController.class);

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public ResponseEntity<List<Course>> getAll() {
        log.info("GET /api/courses - lay danh sach tat ca course");
        List<Course> list = courseService.getAll();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Course> getById(@PathVariable Long id) {
        log.info("GET /api/courses/{} - lay course theo id", id);
        try {
            Optional<Course> result = courseService.getById(id);
            if (result.isEmpty()) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(result.get());
        } catch (RuntimeException e) {
            log.error("Loi khi lay course id={}: {}", id, e.getMessage());
            return ResponseEntity.internalServerError().build();
        }
    }

    @PostMapping
    public ResponseEntity<Course> create(@RequestBody Course course) {
        log.info("POST /api/courses - tao moi course");
        try {
            Course created = courseService.create(course);
            return ResponseEntity.status(201).body(created);
        } catch (RuntimeException e) {
            log.error("Loi khi tao course: {}", e.getMessage());
            return ResponseEntity.internalServerError().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Course> update(@PathVariable Long id, @RequestBody Course course) {
        log.info("PUT /api/courses/{} - cap nhat course", id);
        try {
            Optional<Course> updated = courseService.update(id, course);
            if (updated.isEmpty()) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(updated.get());
        } catch (RuntimeException e) {
            log.error("Loi khi cap nhat course id={}: {}", id, e.getMessage());
            return ResponseEntity.internalServerError().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        log.info("DELETE /api/courses/{} - xoa course", id);
        try {
            boolean deleted = courseService.delete(id);
            if (!deleted) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok("Xoa course thanh cong");
        } catch (RuntimeException e) {
            log.error("Loi khi xoa course id={}: {}", id, e.getMessage());
            return ResponseEntity.internalServerError().build();
        }
    }
}
