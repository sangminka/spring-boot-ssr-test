package com.example.spring_boot_ssr_test.guestbook;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GuestbookService {
    private final GuestbookRepository guestbookRepository;

    public List<Guestbook> findAll() {
        return guestbookRepository.findAllByOrderByCreatedAtDescIdDesc();
    }

    public void write(String author, String content) {
        Guestbook guestbook = new Guestbook();
        guestbook.setAuthor(author);
        guestbook.setContent(content);
        guestbookRepository.save(guestbook);
    }

    public void delete(Long id) {
        guestbookRepository.deleteById(id);
    }

}
