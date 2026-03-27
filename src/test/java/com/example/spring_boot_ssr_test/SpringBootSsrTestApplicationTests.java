package com.example.spring_boot_ssr_test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.setup.MockMvcBuilders.webAppContextSetup;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.context.WebApplicationContext;

import com.example.spring_boot_ssr_test.guestbook.Guestbook;
import com.example.spring_boot_ssr_test.guestbook.GuestbookRepository;

@SpringBootTest
class SpringBootSsrTestApplicationTests {

    private MockMvc mockMvc;

    @Autowired
    private WebApplicationContext webApplicationContext;

    @Autowired
    private GuestbookRepository guestbookRepository;

    @BeforeEach
    void setUp() {
        this.mockMvc = webAppContextSetup(this.webApplicationContext).build();
    }

    @Test
    void guestbookListPageRendersSeedData() throws Exception {
        mockMvc.perform(get("/guestbook"))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("관리자")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("작성 시간까지 출력되는지 확인해 보세요.")));
    }

    @Test
    void writeCreatesEntryAndRedirectsToList() throws Exception {
        mockMvc.perform(post("/guestbook/write")
                        .param("author", "새작성자")
                        .param("content", "새 방명록 내용"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/guestbook"));

        assertThat(guestbookRepository.findAll())
                .anySatisfy(entry -> {
                    assertThat(entry.getAuthor()).isEqualTo("새작성자");
                    assertThat(entry.getContent()).isEqualTo("새 방명록 내용");
                });
    }

    @Test
    void deleteRemovesEntryAndRedirectsToList() throws Exception {
        Guestbook guestbook = new Guestbook();
        guestbook.setAuthor("삭제대상");
        guestbook.setContent("지워질 메시지");
        Long id = guestbookRepository.save(guestbook).getId();

        mockMvc.perform(post("/guestbook/" + id + "/delete"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/guestbook"));

        assertThat(guestbookRepository.findById(id)).isEmpty();
    }
}
