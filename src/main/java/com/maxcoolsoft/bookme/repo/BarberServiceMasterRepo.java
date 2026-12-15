package com.maxcoolsoft.bookme.repo;

import com.maxcoolsoft.bookme.entity.BarberServiceMaster;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@EnableJpaRepositories
public interface BarberServiceMasterRepo extends JpaRepository<BarberServiceMaster, Integer> {
    List<BarberServiceMaster> findAllByIsActiveEquals(Integer id);
}
