package com.eckofox.ImageFile;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface ImageFileRepository extends JpaRepository<ImageFile, UUID> {
}
