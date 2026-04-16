package com.aaymca.service;

import com.aaymca.dto.HomePillarDto;
import com.aaymca.dto.HomeResponse;
import com.aaymca.dto.HomeStatDto;
import com.aaymca.model.HomePage;
import com.aaymca.model.HomePagePillar;
import com.aaymca.model.HomePageStat;
import com.aaymca.repository.HomePagePillarRepository;
import com.aaymca.repository.HomePageRepository;
import com.aaymca.repository.HomePageStatRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class HomeService {

    private final HomePageRepository homePageRepository;
    private final HomePageStatRepository homePageStatRepository;
    private final HomePagePillarRepository homePagePillarRepository;

    public HomeService(
            HomePageRepository homePageRepository,
            HomePageStatRepository homePageStatRepository,
            HomePagePillarRepository homePagePillarRepository
    ) {
        this.homePageRepository = homePageRepository;
        this.homePageStatRepository = homePageStatRepository;
        this.homePagePillarRepository = homePagePillarRepository;
    }

    public HomeResponse getHomePage() {
        HomePage homePage = homePageRepository.findById(1L)
                .orElseThrow(() -> new RuntimeException("Home page data not found"));

        List<HomePageStat> stats = homePageStatRepository.findByHomePageIdOrderByDisplayOrderAsc(homePage.getId());
        List<HomePagePillar> pillars = homePagePillarRepository.findByHomePageIdOrderByDisplayOrderAsc(homePage.getId());

        List<HomeStatDto> statDtos = stats.stream()
                .map(stat -> new HomeStatDto(
                        stat.getId(),
                        stat.getNumberText(),
                        stat.getLabel(),
                        stat.getStyle(),
                        stat.getDisplayOrder()
                ))
                .collect(Collectors.toList());

        List<HomePillarDto> pillarDtos = pillars.stream()
                .map(pillar -> new HomePillarDto(
                        pillar.getId(),
                        pillar.getIcon(),
                        pillar.getTitle(),
                        pillar.getText(),
                        pillar.getImage(),
                        pillar.getLink(),
                        pillar.getDisplayOrder()
                ))
                .collect(Collectors.toList());

        return new HomeResponse(
                homePage.getId(),
                homePage.getHeroImage(),
                homePage.getVisionImage(),
                statDtos,
                pillarDtos
        );
    }
}