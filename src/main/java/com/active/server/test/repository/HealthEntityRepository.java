package com.active.server.test.repository;

import com.active.server.test.entity.HealthEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HealthEntityRepository extends JpaRepository<HealthEntity, Long> {

}
