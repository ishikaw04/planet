package com.example.planet.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class VarietyDetail {
    // 登録品種
    private Integer applicationNo;
    private String varietyName;
    private String varietyNameKana;
    private String registrationNo;
    private String plantType;
    private String applicant;
    private LocalDate publicationDate;
    private LocalDate registrationPublicationDate;
    
    // 流通品種
    private String productName;
    private String productNameKana;
    private String commonName;
    
    // 判定用フラグ
    private boolean isRegistered;
    
    // お気に入り状態
    private boolean isFavorite;
}