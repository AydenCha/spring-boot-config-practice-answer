package com.codeit.note.service.basic;

import com.codeit.note.domain.Note;
import com.codeit.note.repository.NoteRepository;
import com.codeit.note.service.NoteService;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class BasicNoteService implements NoteService {

    private static final Logger log = LoggerFactory.getLogger(BasicNoteService.class);

    private final NoteRepository noteRepository;

    public BasicNoteService(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    @Override
    public Note create(String title, String content) {
        // {} 자리에 뒤의 값이 들어갑니다.
        log.debug("노트 저장을 시작합니다. 제목: {}", title);
        Note note = noteRepository.save(new Note(title, content, System.currentTimeMillis()));
        log.info("노트를 저장했습니다. {}", note);
        return note;
    }

    @Override
    public Note find(UUID id) {
        return noteRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("노트가 없습니다: " + id));
    }

    @Override
    public List<Note> findAll() {
        return noteRepository.findAll();
    }

    @Override
    public void delete(UUID id) {
        noteRepository.deleteById(id);
    }
}
