package com.impact.lesson18.Repository;

import com.impact.lesson18.Entity.UserPersonalData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserPersonalDataRepository extends JpaRepository<UserPersonalData, Long> {
}
