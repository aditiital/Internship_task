
package com.teztecch.portal.repository;

import com.teztecch.portal.entity.StudentSkill;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface StudentSkillRepository
        extends JpaRepository<StudentSkill, Long> {

    List<StudentSkill> findByStudentProfileId(Integer studentProfileId);

    boolean existsByStudentProfileIdAndSkillId(
        Integer studentProfileId,
        Long skillId
    );
}
