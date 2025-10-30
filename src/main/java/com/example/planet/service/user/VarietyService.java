package com.example.planet.service.user;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.planet.dto.VarietyDetail;
import com.example.planet.dto.VarietySearchResult;
import com.example.planet.entity.DistributedVarieties;
import com.example.planet.entity.RegisteredVarieties;
import com.example.planet.repository.user.DistributedVarietiesRepository;
import com.example.planet.repository.user.FavoritesRepository;
import com.example.planet.repository.user.RegisteredVarietiesRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class VarietyService {

    private final RegisteredVarietiesRepository registeredRepo;
    private final DistributedVarietiesRepository distributedRepo;
    private final FavoritesRepository favoritesRepo;

    /**
     * 登録品種・流通品種を検索し DTO に変換して返す
     */
    public List<VarietySearchResult> search(String keyword, String plantType, String applicant) {
        List<VarietySearchResult> results = new ArrayList<>();

        // 登録品種を取得（流通品種をJOINして統合）
        registeredRepo.searchByConditions(keyword, plantType, applicant)
                .forEach(r -> results.add(toSearchResult(r)));

        // 登録品種に紐づかない流通品種も検索（孤立データ対応）
        distributedRepo.searchByConditions(keyword, plantType, applicant).forEach(d -> {
            boolean existsInRegistered = registeredRepo.existsById(d.getApplicationNo());
            if (!existsInRegistered) {
                results.add(toSearchResult(d));
            }
        });

        return results;
    }

    /**
     * 品種詳細取得
     */
    public Optional<VarietyDetail> getDetail(Integer applicationNo, Integer userId) {
        // 登録品種優先（流通品種もJOINされている）
        Optional<VarietyDetail> detail = registeredRepo.findById(applicationNo)
                .map(r -> toVarietyDetail(r, userId));

        if (detail.isPresent()) return detail;

        // 登録品種がない場合のみ流通品種を参照
        return distributedRepo.findById(applicationNo)
                .map(d -> toVarietyDetail(d, userId));
    }

    // -----------------------------
    // DTO 変換ヘルパー
    // -----------------------------

    private VarietySearchResult toSearchResult(RegisteredVarieties r) {
        DistributedVarieties d = r.getDistributedVariety();
        return new VarietySearchResult(
                r.getApplicationNo(),
                r.getVarietyName(),
                r.getVarietyNameKana(),
                r.getRegistrationNo(),
                r.getPlantType(),
                r.getApplicant(),
                r.getPublicationDate(),
                r.getRegistrationPublicationDate(),
                d != null ? d.getProductName() : null,
                d != null ? d.getProductNameKana() : null,
                d != null ? d.getCommonName() : null,
                true
        );
    }

    private VarietySearchResult toSearchResult(DistributedVarieties d) {
        return new VarietySearchResult(
                d.getApplicationNo(),
                null, null, null, null, null, null, null,
                d.getProductName(),
                d.getProductNameKana(),
                d.getCommonName(),
                false
        );
    }

    private VarietyDetail toVarietyDetail(RegisteredVarieties r, Integer userId) {
        boolean isFav = userId != null && favoritesRepo.existsByUserIdAndApplicationNo(userId, r.getApplicationNo());
        DistributedVarieties d = r.getDistributedVariety();

        return new VarietyDetail(
                r.getApplicationNo(),
                r.getVarietyName(),
                r.getVarietyNameKana(),
                r.getRegistrationNo(),
                r.getPlantType(),
                r.getApplicant(),
                r.getPublicationDate(),
                r.getRegistrationPublicationDate(),
                d != null ? d.getProductName() : null,
                d != null ? d.getProductNameKana() : null,
                d != null ? d.getCommonName() : null,
                true,
                isFav
        );
    }

    private VarietyDetail toVarietyDetail(DistributedVarieties d, Integer userId) {
        boolean isFav = userId != null && favoritesRepo.existsByUserIdAndApplicationNo(userId, d.getApplicationNo());
        return new VarietyDetail(
                d.getApplicationNo(),
                null, null, null, null, null, null, null,
                d.getProductName(),
                d.getProductNameKana(),
                d.getCommonName(),
                false,
                isFav
        );
    }
}
