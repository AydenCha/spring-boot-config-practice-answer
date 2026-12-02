package com.codeit.note;

import com.codeit.note.service.NoteService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class NoteApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(NoteApplication.class, args);

        // 컨테이너에서 Service Bean을 꺼냅니다. new로 만들지 않습니다.
        NoteService noteService = context.getBean(NoteService.class);
        noteService.create("오늘 배운 것", "IoC와 DI");
        noteService.create("내일 할 것", "Bean 등록 복습");
        System.out.println("[노트 목록] " + noteService.findAll().size() + "개");
    }
}
