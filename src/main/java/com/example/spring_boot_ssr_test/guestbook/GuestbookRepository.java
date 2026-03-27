package com.example.spring_boot_ssr_test.guestbook;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface GuestbookRepository extends JpaRepository<Guestbook, Long> {
    List<Guestbook> findAllByOrderByCreatedAtDescIdDesc();
}
