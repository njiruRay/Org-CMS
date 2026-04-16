package com.aaymca.repository;

import com.aaymca.model.HomePage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HomePageRepository extends JpaRepository<HomePage, Long> {
}