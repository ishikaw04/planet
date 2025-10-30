package com.example.planet.service.user;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.planet.dto.VarietySearchResult;
import com.example.planet.entity.DistributedVarieties;
import com.example.planet.entity.RegisteredVarieties;
import com.example.planet.repository.user.DistributedVarietiesRepository;
import com.example.planet.repository.user.RegisteredVarietiesRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SearchService {

    private final RegisteredVarietiesRepository registeredRepo;
    private final DistributedVarietiesRepository distributedRepo;

    /**
     * 登録品種・流通品種を検索し DTO に変換して返す
     */
    public List<VarietySearchResult> search(String keyword, String plantType, String applicant) {
        List<VarietySearchResult> results = new ArrayList<>();

     // 1. 登録品種検索
        List<RegisteredVarieties> registeredList = registeredRepo.searchByConditions(keyword, plantType, applicant);
        for (RegisteredVarieties r : registeredList) {
            results.add(new VarietySearchResult(
                r.getApplicationNo(),
                r.getVarietyName(),
                r.getVarietyNameKana(),
                r.getRegistrationNo(),
                r.getPlantType(),
                r.getApplicant(),
                r.getPublicationDate(),
                r.getRegistrationPublicationDate(),
                null, // productName
                null, // productNameKana
                null, // commonName
                true
            ));
        }

     // 2. 登録品種でヒットしなかった場合のみ流通品種検索
        if (registeredList.isEmpty()) {
            List<DistributedVarieties> distributedList = distributedRepo.searchByConditions(keyword, plantType, applicant);
            for (DistributedVarieties d : distributedList) {
                results.add(new VarietySearchResult(
                    d.getApplicationNo(),
                    null, // varietyName
                    null, // varietyNameKana
                    null, // registrationNo
                    null, // plantType
                    null, // applicant
                    null, // publicationDate
                    null, // registrationPublicationDate
                    d.getProductName(),
                    d.getProductNameKana(),
                    d.getCommonName(),
                    false
                ));
            }
        }

        return results;
    }
}
