package com.example.planet.controller.user;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.planet.dto.VarietySearchResult;
import com.example.planet.service.user.SearchService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class SearchController {

    private final SearchService searchService;

    @GetMapping("/search")
    public String search(
        @RequestParam(required = false) String keyword,
        @RequestParam(required = false) String plantType,
        @RequestParam(required = false) String applicant,
        Model model
    ) {
        List<VarietySearchResult> results = searchService.search(keyword, plantType, applicant);
        model.addAttribute("results", results);
        model.addAttribute("keyword", keyword);
        model.addAttribute("plantType", plantType);
        model.addAttribute("applicant", applicant);
        return "user/search_results";
    }
}