package com.maxcoolsoft.bookme.repo;

import com.maxcoolsoft.bookme.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@EnableJpaRepositories
public interface BookingRepo extends JpaRepository<Booking, Integer> {
    List<Booking> findAllByIsActiveEquals(Integer id);
}
