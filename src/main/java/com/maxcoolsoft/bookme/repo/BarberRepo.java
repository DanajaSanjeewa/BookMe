package com.maxcoolsoft.bookme.repo;

import com.maxcoolsoft.bookme.entity.Barber;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@EnableJpaRepositories
public interface BarberRepo extends JpaRepository<Barber, Integer> {
    List<Barber> findAllByIsActiveEquals(Integer id);
}
