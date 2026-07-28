package com.olympic.management.service.impl;

import com.olympic.management.dto.DashboardStatsResponse;
import com.olympic.management.enums.MedalType;
import com.olympic.management.repository.AthleteRepository;
import com.olympic.management.repository.CountryRepository;
import com.olympic.management.repository.ResultRepository;
import com.olympic.management.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.olympic.management.dto.CountryRankingResponse;
import com.olympic.management.entity.Country;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {

    private final AthleteRepository athleteRepository;
    private final CountryRepository countryRepository;
    private final ResultRepository resultRepository;

    @Override
    public DashboardStatsResponse getStats() {

        long athletes = athleteRepository.count();

        long countries = countryRepository.count();

        long gold = resultRepository.countByMedal(MedalType.GOLD);
        long silver = resultRepository.countByMedal(MedalType.SILVER);
        long bronze = resultRepository.countByMedal(MedalType.BRONZE);

        long totalMedals = gold + silver + bronze;

        return DashboardStatsResponse.builder()
                .athletes(athletes)
                .countries(countries)
                .gold(gold)
                .silver(silver)
                .bronze(bronze)
                .totalMedals(totalMedals)
                .build();
    }

    @Override
    public List<CountryRankingResponse> getRanking() {

        List<CountryRankingResponse> ranking = new ArrayList<>();

        for (Country country : countryRepository.findAll()) {

            long gold = resultRepository.countByAthlete_Country_IdAndMedal(
                    country.getId(), MedalType.GOLD);

            long silver = resultRepository.countByAthlete_Country_IdAndMedal(
                    country.getId(), MedalType.SILVER);

            long bronze = resultRepository.countByAthlete_Country_IdAndMedal(
                    country.getId(), MedalType.BRONZE);

            long total = gold + silver + bronze;

            long points = (gold * 7) + (silver * 4) + bronze;

            ranking.add(
                    CountryRankingResponse.builder()
                            .country(country.getName())
                            .gold(gold)
                            .silver(silver)
                            .bronze(bronze)
                            .total(total)
                            .points(points)
                            .build()
            );
        }

        ranking.sort(
                Comparator.comparingLong(CountryRankingResponse::getPoints)
                        .reversed()
                        .thenComparing(
                                Comparator.comparingLong(CountryRankingResponse::getGold)
                                        .reversed()
                        )
                        .thenComparing(
                                Comparator.comparingLong(CountryRankingResponse::getSilver)
                                        .reversed()
                        )
                        .thenComparing(
                                Comparator.comparingLong(CountryRankingResponse::getBronze)
                                        .reversed()
                        )
        );

        for (int i = 0; i < ranking.size(); i++) {
            ranking.get(i).setRank(i + 1);
        }

        return ranking;
    }
}