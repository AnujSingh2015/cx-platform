package com.facient.cx.user.repository.mysql;

import com.facient.cx.user.model.entity.mysql.UserDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FacientUserRepository extends JpaRepository<UserDetails, Long> {

}
