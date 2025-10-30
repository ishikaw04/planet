package com.example.planet.repository.user;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.planet.entity.Inquiries;

@Repository
public interface InquiriesRepository extends JpaRepository<Inquiries, Integer> {

    // ログインユーザーのお問い合わせ履歴を取得
    List<Inquiries> findByUserIdOrderBySentAtDesc(Integer userId);
}
