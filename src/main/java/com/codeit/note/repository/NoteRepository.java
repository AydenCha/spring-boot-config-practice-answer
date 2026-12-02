package com.codeit.note.repository;

import com.codeit.note.domain.Note;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface NoteRepository {

    Note save(Note note);

    Optional<Note> findById(UUID id);

    List<Note> findAll();

    void deleteById(UUID id);
}
