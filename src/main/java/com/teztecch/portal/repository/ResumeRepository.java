
package com.teztecch.portal.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.teztecch.portal.entity.Resume;

public interface ResumeRepository extends JpaRepository<Resume, Long> {

    List<Resume> findByUserIdOrderByUploadedAtDesc(Integer userId);

    Optional<Resume> findByUserIdAndIsPrimaryTrue(Integer userId);

    long countByUserId(Integer userId);
}
