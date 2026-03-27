package com.example.spring_boot_ssr_test.guestbook;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RequestMapping("/guestbook")
public class GuestbookController {

    private final GuestbookService guestbookService;

    @GetMapping("")
    public String list(Model model) {
        List<Guestbook> guestbook = guestbookService.findAll();
        model.addAttribute("list", guestbook);
        return "guestbook/list";
    }

    @GetMapping("/write")
    public String write() {
        return "guestbook/write";
    }

    @PostMapping("/write")
    public String write(@RequestParam String author, @RequestParam String content) {
        guestbookService.write(author, content);
        return "redirect:/guestbook";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        guestbookService.delete(id);
        return "redirect:/guestbook";
    }

}
