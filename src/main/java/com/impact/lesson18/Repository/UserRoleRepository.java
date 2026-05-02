package com.impact.lesson18.Repository;

import com.impact.lesson18.Entity.UserRole;
import com.impact.lesson18.Entity.UserRoleId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRoleRepository extends JpaRepository<UserRole, UserRoleId> {
}
