package com.example.planet.service.user;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.planet.entity.Inquiries;
import com.example.planet.entity.InquiryStatus;
import com.example.planet.repository.user.InquiriesRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class InquiriesService {

    private final InquiriesRepository inquiriesRepository;

    /**
     * お問い合わせ送信処理
     */
    @Transactional
    public Inquiries sendInquiry(Integer userId, String subject, String message) {
        Inquiries inquiry = new Inquiries();
        inquiry.setUserId(userId);
        inquiry.setSubject(subject);
        inquiry.setMessage(message);
        inquiry.setStatus(InquiryStatus.UNANSWERED); // 初期ステータス: 未対応
        inquiry.setSentAt(LocalDate.now());

        return inquiriesRepository.save(inquiry);
    }

    /**
     * ログインユーザーのお問い合わせ一覧取得
     */
    public List<Inquiries> getUserInquiries(Integer userId) {
        return inquiriesRepository.findByUserIdOrderBySentAtDesc(userId);
    }
}
