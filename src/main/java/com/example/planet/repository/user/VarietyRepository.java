package com.example.planet.repository.user;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.planet.dto.VarietyDetail;
import com.example.planet.entity.RegisteredVarieties;

public interface VarietyRepository extends JpaRepository<RegisteredVarieties, Integer> {

    @Query("""
        SELECT new com.example.planet.dto.VarietyDetail(
            rv.applicationNo,
            rv.varietyName,
            rv.varietyNameKana,
            rv.registrationNo,
            rv.plantType,
            rv.applicant,
            rv.publicationDate,
            rv.registrationPublicationDate,
            dv.productName,
            dv.productNameKana,
            dv.commonName,
            CASE WHEN rv.registrationNo IS NOT NULL THEN true ELSE false END,
            CASE WHEN f.userId IS NOT NULL THEN true ELSE false END
        )
        FROM RegisteredVarieties rv
        LEFT JOIN rv.distributedVariety dv
        LEFT JOIN Favorites f ON f.applicationNo = rv.applicationNo AND f.userId = :userId
        WHERE rv.applicationNo = :applicationNo
        """)
    Optional<VarietyDetail> getDetail(
        @Param("applicationNo") Integer applicationNo,
        @Param("userId") Integer userId
    );
}
