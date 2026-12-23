
package com.teztecch.portal.repository;

import com.teztecch.portal.entity.Internship;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface InternshipRepository extends JpaRepository<Internship, Integer> {

    List<Internship> findByTitleContainingIgnoreCase(String title);

    List<Internship> findByLocationContainingIgnoreCase(String location);

    List<Internship> findByCompanyId(Long companyId);
}
