package com.olympic.management.controller;

import com.olympic.management.dto.MedalTableResponse;
import com.olympic.management.service.MedalTableService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController @RequestMapping("/api/medal-table")
@RequiredArgsConstructor
public class MedalTableController {
    private final MedalTableService medalTableService;
    @GetMapping("/table")
    public List<MedalTableResponse> getMedalTable()
    {
        return medalTableService.getMedalTable();
    }
}