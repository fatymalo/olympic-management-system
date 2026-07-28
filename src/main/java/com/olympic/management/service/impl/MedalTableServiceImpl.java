package com.olympic.management.service.impl;

import com.olympic.management.dto.MedalTableResponse;
import com.olympic.management.entity.Country;
import com.olympic.management.enums.MedalType;
import com.olympic.management.repository.CountryRepository;
import com.olympic.management.repository.ResultRepository;
import com.olympic.management.service.MedalTableService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MedalTableServiceImpl implements MedalTableService {

    private final CountryRepository countryRepository;
    private final ResultRepository resultRepository;

    @Override
    public List<MedalTableResponse> getMedalTable() {

        return countryRepository.findAll()
                .stream()
                .map(this::createMedalTable)
                .sorted(
                        Comparator.comparingLong(MedalTableResponse::getGold)
                                .reversed()
                                .thenComparing(
                                        Comparator.comparingLong(MedalTableResponse::getSilver)
                                                .reversed()
                                )
                                .thenComparing(
                                        Comparator.comparingLong(MedalTableResponse::getBronze)
                                                .reversed()
                                )
                )
                .toList();
    }

    private MedalTableResponse createMedalTable(Country country) {

        long gold = resultRepository.countByAthlete_Country_IdAndMedal(
                country.getId(),
                MedalType.GOLD
        );

        long silver = resultRepository.countByAthlete_Country_IdAndMedal(
                country.getId(),
                MedalType.SILVER
        );

        long bronze = resultRepository.countByAthlete_Country_IdAndMedal(
                country.getId(),
                MedalType.BRONZE
        );

        long total = gold + silver + bronze;

        return MedalTableResponse.builder()
                .country(country.getName())
                .gold(gold)
                .silver(silver)
                .bronze(bronze)
                .total(total)
                .build();
    }
}