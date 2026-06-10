package com.facient.cx.user.repository.mysql;


import com.facient.cx.user.model.entity.mysql.UserExperience;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserExperienceRepository
        extends JpaRepository<UserExperience, Long> {

    List<UserExperience> findByUserId(Long userId);
}
