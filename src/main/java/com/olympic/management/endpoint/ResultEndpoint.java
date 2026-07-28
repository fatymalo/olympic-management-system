package com.olympic.management.endpoint;

import com.olympic.management.repository.ResultRepository;
import com.olympic.management.soap.GetResultsRequest;
import com.olympic.management.soap.GetResultsResponse;
import com.olympic.management.soap.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
@RequiredArgsConstructor
public class ResultEndpoint {

    private static final String NAMESPACE_URI =
            "http://olympic.management.com/soap";

    private final ResultRepository resultRepository;

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getResultsRequest")
    @ResponsePayload
    public GetResultsResponse getResults(
            @RequestPayload GetResultsRequest request) {

        GetResultsResponse response = new GetResultsResponse();

        resultRepository.findAll().forEach(r -> {

            Result result = new Result();

            result.setId(r.getId());
            result.setRank(r.getRank());
            result.setPerformance(r.getPerformance());

            if (r.getMedal() != null) {
                result.setMedal(r.getMedal().name());
            }

            result.setAthlete(
                    r.getAthlete().getFirstName() + " " +
                            r.getAthlete().getLastName()
            );

            result.setEvent(r.getEvent().getName());

            response.getResult().add(result);
        });

        return response;
    }
}