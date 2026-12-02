package com.codeit.note.repository.jcf;

import com.codeit.note.domain.Note;
import com.codeit.note.repository.NoteRepository;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Repository;

@Repository
public class JcfNoteRepository implements NoteRepository {

    private final Map<UUID, Note> data = new HashMap<>();

    @Override
    public Note save(Note note) {
        data.put(note.getId(), note);
        return note;
    }

    @Override
    public Optional<Note> findById(UUID id) {
        return Optional.ofNullable(data.get(id));
    }

    @Override
    public List<Note> findAll() {
        return new ArrayList<>(data.values());
    }

    @Override
    public void deleteById(UUID id) {
        data.remove(id);
    }
}
