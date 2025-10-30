package com.example.planet.repository.user;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.planet.entity.DistributedVarieties;

@Repository
public interface DistributedVarietiesRepository extends JpaRepository<DistributedVarieties, Integer> {

    /**
     * 流通品種検索
     * keyword: 商品名 / 品種名
     * plantType: 植物の種類(通称名) - 登録品種に対応する場合は null
     * applicant: 出願者 / 育成者権者 - 登録品種に対応する場合は null
     */
	@Query("SELECT d FROM DistributedVarieties d " +
	           "WHERE (:keyword IS NULL OR d.productName LIKE %:keyword% OR d.productNameKana LIKE %:keyword%) " +
	           "AND (:plantType IS NULL OR d.commonName LIKE %:plantType%) " +
	           "AND (:applicant IS NULL OR d.productName LIKE %:applicant%)") // applicantがない場合は適宜調整
	    List<DistributedVarieties> searchByConditions(@Param("keyword") String keyword,
	                                                  @Param("plantType") String plantType,
	                                                  @Param("applicant") String applicant);
	
	// 登録品種に関連するワードがない場合の流通品種検索用
    List<DistributedVarieties> findByProductNameContainingIgnoreCaseOrProductNameKanaContainingIgnoreCase(
            String productName, String productNameKana);
}