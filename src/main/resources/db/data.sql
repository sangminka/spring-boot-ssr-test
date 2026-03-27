DELETE FROM guestbook;

INSERT INTO guestbook (author, content, created_at) VALUES
('코덱스', '첫 번째 방명록입니다. H2에서도 한글이 잘 보이는지 확인해 보세요.', TIMESTAMP '2026-03-27 09:00:00'),
('스프링유저', 'Mustache 리스트 렌더링 테스트 중입니다.', TIMESTAMP '2026-03-27 09:30:00'),
('테스터', '삭제도 되는지 같이 확인해 주세요.', TIMESTAMP '2026-03-27 10:00:00'),
('관리자', '작성 시간까지 출력되는지 확인해 보세요.', TIMESTAMP '2026-03-27 10:30:00');
