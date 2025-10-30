package com.example.planet.service.user;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.planet.entity.DistributedVarieties;
import com.example.planet.repository.user.DistributedVarietiesRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserSearchService {

    private final DistributedVarietiesRepository distributedVarietiesRepository;

    /**
     * 検索処理
     */
    public List<DistributedVarieties> searchVarieties(String keyword, String plantType, String applicant) {
        return distributedVarietiesRepository.searchByConditions(keyword, plantType, applicant);
    }
}