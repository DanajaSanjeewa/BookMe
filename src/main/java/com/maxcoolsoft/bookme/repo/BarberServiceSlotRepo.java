package com.maxcoolsoft.bookme.repo;

import com.maxcoolsoft.bookme.entity.BarberServiceSlot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@EnableJpaRepositories
public interface BarberServiceSlotRepo extends JpaRepository<BarberServiceSlot, Integer> {
    List<BarberServiceSlot> findAllByIsActiveEquals(Integer id);
}
