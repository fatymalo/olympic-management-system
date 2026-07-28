package com.olympic.management.endpoint;

import com.olympic.management.repository.AthleteRepository;
import com.olympic.management.soap.Athlete;
import com.olympic.management.soap.GetAthletesRequest;
import com.olympic.management.soap.GetAthletesResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
@RequiredArgsConstructor
public class AthleteEndpoint {

    private static final String NAMESPACE_URI =
            "http://olympic.management.com/soap";

    private final AthleteRepository athleteRepository;

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getAthletesRequest")
    @ResponsePayload
    public GetAthletesResponse getAthletes(
            @RequestPayload GetAthletesRequest request) {

        GetAthletesResponse response = new GetAthletesResponse();

        athleteRepository.findAll().forEach(a -> {

            Athlete athlete = new Athlete();

            athlete.setId(a.getId());
            athlete.setFirstName(a.getFirstName());
            athlete.setLastName(a.getLastName());
            athlete.setGender(a.getGender().toString());

            response.getAthlete().add(athlete);
        });

        return response;
    }
}