package com.olympic.management.endpoint;

import com.olympic.management.dto.MedalTableResponse;
import com.olympic.management.service.MedalTableService;
import lombok.RequiredArgsConstructor;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import com.olympic.management.soap.GetMedalTableRequest;
import com.olympic.management.soap.GetMedalTableResponse;
import com.olympic.management.soap.MedalTable;

@Endpoint
@RequiredArgsConstructor
public class MedalTableEndpoint {

    private static final String NAMESPACE_URI =
            "http://olympic.management.com/soap";

    private final MedalTableService medalTableService;

    @PayloadRoot(namespace = NAMESPACE_URI,
            localPart = "getMedalTableRequest")
    @ResponsePayload
    public GetMedalTableResponse getMedalTable(
            @RequestPayload GetMedalTableRequest request) {

        GetMedalTableResponse response = new GetMedalTableResponse();

        for (MedalTableResponse dto : medalTableService.getMedalTable()) {

            MedalTable medal = new MedalTable();

            medal.setCountry(dto.getCountry());
            medal.setGold((int) dto.getGold());
            medal.setSilver((int) dto.getSilver());
            medal.setBronze((int) dto.getBronze());
            medal.setTotal((int) dto.getTotal());

            response.getMedalTable().add(medal);
        }

        return response;
    }
}