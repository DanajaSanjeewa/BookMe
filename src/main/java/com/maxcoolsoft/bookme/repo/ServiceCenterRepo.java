package com.maxcoolsoft.bookme.repo;

import com.maxcoolsoft.bookme.entity.ServiceCenter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@EnableJpaRepositories
public interface ServiceCenterRepo extends JpaRepository<ServiceCenter, Integer> {
    List<ServiceCenter> findAllByIsActiveEquals(Integer id);
}
