package com.example.planet.repository.user;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.planet.entity.RegisteredVarieties;

@Repository
public interface RegisteredVarietiesRepository extends JpaRepository<RegisteredVarieties, Integer> {

    /**
     * 登録品種検索
     * keyword: 品種名 / 品種名カナ
     * plantType: 植物の種類
     * applicant: 出願者
     */
    @Query("SELECT r FROM RegisteredVarieties r " +
           "WHERE (:keyword IS NULL OR r.varietyName LIKE %:keyword% OR r.varietyNameKana LIKE %:keyword%) " +
           "AND (:plantType IS NULL OR r.plantType LIKE %:plantType%) " +
           "AND (:applicant IS NULL OR r.applicant LIKE %:applicant%)")
    List<RegisteredVarieties> searchByConditions(@Param("keyword") String keyword,
                                                 @Param("plantType") String plantType,
                                                 @Param("applicant") String applicant);
}
