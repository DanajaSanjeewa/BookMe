package com.maxcoolsoft.bookme.repo;

import com.maxcoolsoft.bookme.entity.ServiceCenterDateSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@EnableJpaRepositories
public interface ServiceCenterDateScheduleRepo extends JpaRepository<ServiceCenterDateSchedule, Integer> {
    List<ServiceCenterDateSchedule> findAllByIsActiveEquals(Integer id);
}
