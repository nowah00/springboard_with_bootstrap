use sqldb;

create table board

(
    bno        int auto_increment
        primary key,
    title      varchar(500)                          not null,
    content    varchar(2000)                         not null,
    writer     varchar(100)                          not null,
    regDate    timestamp default current_timestamp() null,
    updateDate timestamp default current_timestamp() null
);

insert into board(title, content, writer)
values ("boardTest", "boardContent", "user00");
select *
from board;


INSERT INTO board(title, content, writer)
values ("boardNewTest2", "boardContent2", "khw2");

TRUNCATE board;

# 10000건 더미데이터 입력
insert into board(title, content, writer)
select title, content, writer
from board;

select count(*)
from board;

INSERT INTO board(title, content, writer)
values ("boardNewTest2", "boardContent2", "khw2");

CREATE TABLE reply
(
    rno        int AUTO_INCREMENT PRIMARY KEY,
    bno        int                                 NOT NULL,
    replyText  VARCHAR(2000)                       NOT NULL,
    replyer    VARCHAR(100)                        NOT NULL,
    regDate    TIMESTAMP DEFAULT CURRENT_TIMESTAMP NULL,
    updateDate TIMESTAMP DEFAULT CURRENT_TIMESTAMP NULL,
    CONSTRAINT fk_reply_board FOREIGN KEY (bno) REFERENCES board (bno)
);

INSERT INTO reply (bno,replyText,replyer) VALUES (1526, '1526번 첫번째 댓글', 'khw');
SELECT * FROM reply;
