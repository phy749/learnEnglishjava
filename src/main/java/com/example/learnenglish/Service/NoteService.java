package com.example.learnenglish.Service;

import com.example.learnenglish.Contant.ErrorCode;
import com.example.learnenglish.Dto.Response;
import com.example.learnenglish.Entity.Notes;
import com.example.learnenglish.Exception.AppException;
import com.example.learnenglish.IService.INoteService;
import com.example.learnenglish.Repository.CategoriesRepository;
import com.example.learnenglish.Repository.NoteRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NoteService implements INoteService {

    private final NoteRepository noteRepository;
    private final CategoriesRepository categoriesRepository;

    public Response GetDetailNotebyCategory(int categoryid) {
        categoriesRepository.findById(categoryid)
                .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_EXISTED));
        List<Notes> notes = noteRepository.findByCategory_CategoryId(categoryid);
        if (notes == null || notes.isEmpty()) {
            throw new AppException(ErrorCode.NOTE_NOT_EXISTED);
        }
        return Response.builder()
                .status(true)
                .message(notes)
                .build();
    }

    public Response GetAllNote() {
        List<Notes> notes = noteRepository.findAll();
        if (notes.isEmpty()) {
            return Response.builder()
                    .status(false)
                    .message(new AppException(ErrorCode.NOTE_NOT_EXISTED))
                    .build();
        }
        return Response.builder()
                .status(true)
                .message(notes)
                .build();
    }

    public Response GetDetailNoteById(int noteid) {
        Notes note = noteRepository.findById(noteid)
                .orElseThrow(() -> new AppException(ErrorCode.NOTE_NOT_EXISTED));
        return Response.builder()
                .status(true)
                .message(note)
                .build();
    }

    public Response AddNote(Notes addNoteRequest) {
        Notes note = noteRepository.save(addNoteRequest);
        return Response.builder()
                .status(true)
                .message(note)
                .build();
    }

    public Response UpdateNote(int noteid, Notes updateNoteRequest) {
        Notes note = noteRepository.findById(noteid)
                .orElseThrow(() -> new AppException(ErrorCode.NOTE_NOT_EXISTED));
        if (noteid != note.getNoteId()) {
            return Response.builder()
                    .status(false)
                    .message(new AppException(ErrorCode.NOTE_NOT_EXISTED))
                    .build();
        }
        noteRepository.save(note);
        return Response.builder()
                .status(true)
                .message(note)
                .build();
    }

    public Response DeleteNote(int noteid) {
        Notes note = noteRepository.findById(noteid)
                .orElseThrow(() -> new AppException(ErrorCode.NOTE_NOT_EXISTED));
        noteRepository.delete(note);
        return Response.builder()
                .status(true)
                .message(note)
                .build();
    }
}
