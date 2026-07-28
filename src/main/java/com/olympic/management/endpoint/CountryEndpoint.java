package com.olympic.management.endpoint;

import com.olympic.management.repository.CountryRepository;
import com.olympic.management.soap.Country;
import com.olympic.management.soap.GetCountriesRequest;
import com.olympic.management.soap.GetCountriesResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
@RequiredArgsConstructor
public class CountryEndpoint {

    private static final String NAMESPACE_URI =
            "http://olympic.management.com/soap";

    private final CountryRepository countryRepository;

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getCountriesRequest")
    @ResponsePayload
    public GetCountriesResponse getCountries(
            @RequestPayload GetCountriesRequest request) {

        GetCountriesResponse response = new GetCountriesResponse();

        countryRepository.findAll().forEach(c -> {

            Country country = new Country();

            country.setId(c.getId());
            country.setName(c.getName());
            country.setCode(c.getCode());
            country.setContinent(c.getContinent());

            response.getCountry().add(country);
        });

        return response;
    }
}