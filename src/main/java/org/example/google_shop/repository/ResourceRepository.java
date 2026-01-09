package org.example.google_shop.repository;

import org.example.google_shop.entity.resource.Resource;
import org.example.google_shop.entity.resource.ResourceStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ResourceRepository extends JpaRepository<Resource, Long> {
    Optional<Resource> findByKey(String key);

    List<Resource> findAllByStatus(ResourceStatus status);
}