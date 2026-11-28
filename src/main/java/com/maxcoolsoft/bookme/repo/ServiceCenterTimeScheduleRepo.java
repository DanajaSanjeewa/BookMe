package com.maxcoolsoft.bookme.repo;

import com.maxcoolsoft.bookme.entity.ServiceCenterTimeSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@EnableJpaRepositories
public interface ServiceCenterTimeScheduleRepo extends JpaRepository<ServiceCenterTimeSchedule, Integer> {
    List<ServiceCenterTimeSchedule> findAllByIsActiveEquals(Integer id);
}
