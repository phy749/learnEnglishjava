package com.example.learnenglish.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.learnenglish.Contant.ErrorCode;
import com.example.learnenglish.Dto.Response;
import com.example.learnenglish.Entity.Categories;
import com.example.learnenglish.Entity.Writings;
import com.example.learnenglish.Exception.AppException;
import com.example.learnenglish.Repository.WritingsRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class WritingsService {

    private final WritingsRepository writingsRepository;

    public Response GetAllFeedback() {
        List<Writings> writings = writingsRepository.findAll();
        if (writings.isEmpty()) {
            return Response.builder()
                    .status(false)
                    .message(new AppException(ErrorCode.CATEGORY_NOT_EXISTED))
                    .build();
        }
        return Response.builder()
                .status(true)
                .message(writings)
                .build();
    }
    public Response GetDetailWritingById(int writingid) {
        Writings writing = writingsRepository.findById(writingid)
                .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_EXISTED));
        return Response.builder()
                .status(true)
                .message(writing)
                .build();
    }
    public Response AddWriting(Writings addWritingRequest) {
        Writings writing = writingsRepository.save(addWritingRequest);
        return Response.builder()
                .status(true)
                .message(writing)
                .build();
    }
    public Response UpdateWriting(int writingid, Writings updateWritingRequest) {
        Writings writing = writingsRepository.findById(writingid)
                .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_EXISTED));
        if (writingid != writing.getWritingId()) {
            return Response.builder()
                    .status(false)
                    .message(new AppException(ErrorCode.CATEGORY_NOT_EXISTED))
                    .build();
        }
        writingsRepository.save(writing);
        return Response.builder()
                .status(true)
                .message(writing)
                .build();
    }
    public Response DeleteWriting(int writingid) {
        Writings writing = writingsRepository.findById(writingid)
                .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_EXISTED));
        writingsRepository.delete(writing);
        return Response.builder()
                .status(true)
                .message(writing)
                .build();
    }
  
}