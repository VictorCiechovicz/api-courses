package com.rocket.apicourses.repository;

import com.rocket.apicourses.entities.CourseEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface CourserRepository extends JpaRepository<CourseEntity, UUID> {

    Optional<CourseEntity> findById(UUID id);
}
