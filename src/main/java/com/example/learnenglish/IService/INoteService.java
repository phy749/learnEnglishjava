package com.example.learnenglish.IService;

import com.example.learnenglish.Entity.Notes;
import com.example.learnenglish.Dto.Response;

public interface INoteService {
    public Response GetDetailNotebyCategory(int categoryid);
    public Response GetAllNote();
    public Response GetDetailNoteById(int id);
    public Response AddNote(Notes addNotes);
    public Response UpdateNote(int id,Notes updatenotes);
    public Response DeleteNote(int id);
}
