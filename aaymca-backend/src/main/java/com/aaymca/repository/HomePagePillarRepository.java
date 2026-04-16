package com.aaymca.repository;

import com.aaymca.model.HomePagePillar;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HomePagePillarRepository extends JpaRepository<HomePagePillar, Long> {
    List<HomePagePillar> findByHomePageIdOrderByDisplayOrderAsc(Long homePageId);
}