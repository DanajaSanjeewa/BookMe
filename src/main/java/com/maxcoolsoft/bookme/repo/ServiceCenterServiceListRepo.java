package com.maxcoolsoft.bookme.repo;

import com.maxcoolsoft.bookme.entity.ServiceCenterServiceList;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@EnableJpaRepositories
public interface ServiceCenterServiceListRepo extends JpaRepository<ServiceCenterServiceList, Integer> {
    List<ServiceCenterServiceList> findAllByIsActiveEquals(Integer id);
}
