package com.aaymca.repository;

import com.aaymca.model.HomePageStat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HomePageStatRepository extends JpaRepository<HomePageStat, Long> {
    List<HomePageStat> findByHomePageIdOrderByDisplayOrderAsc(Long homePageId);
}