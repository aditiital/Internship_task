
package com.teztecch.portal.repository;

import com.teztecch.portal.entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ApplicationRepository extends JpaRepository<Application, Integer> {

    List<Application> findByUserId(Integer userId);

    List<Application> findByStatus(String status);

    List<Application> findByInternshipId(Integer internshipId);

    boolean existsByUserIdAndInternshipId(Integer userId, Integer internshipId);
}
