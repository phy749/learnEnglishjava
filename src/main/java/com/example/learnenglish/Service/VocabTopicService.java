package com.example.learnenglish.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.learnenglish.Contant.ErrorCode;
import com.example.learnenglish.Dto.Response;
import com.example.learnenglish.Entity.Vocab_topics;
import com.example.learnenglish.Entity.Vocabulary;
import com.example.learnenglish.Exception.AppException;
import com.example.learnenglish.Repository.VocabTopicRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class VocabTopicService {

    private final VocabTopicRepository vocabTopicRepository;

    public Response GetAllVocabTopic() {
        List<Vocab_topics> topics = vocabTopicRepository.findAll();
        if (topics.isEmpty()) {
            return Response.builder()
                    .status(false)
                    .message(new AppException(ErrorCode.VOCABULARY_NOT_EXISTED))
                    .build();
        }
        return Response.builder()
                .status(true)
                .message(topics)
                .build();
    }  
    public Response GetDetailVocabTopicById(int topicid) {
        Vocab_topics topic = vocabTopicRepository.findById(topicid)
                .orElseThrow(() -> new AppException(ErrorCode.VOCABULARY_NOT_EXISTED));
        return Response.builder()
                .status(true)
                .message(topic)
                .build();
    }   
    public Response AddVocabTopic(Vocab_topics addVocabTopicRequest) {
        Vocab_topics topic = vocabTopicRepository.save(addVocabTopicRequest);
        return Response.builder()
                .status(true)
                .message(topic)
                .build();
    }
    public Response UpdateVocabTopic(int topicid, Vocab_topics updateVocabTopicRequest) {
        Vocab_topics topic = vocabTopicRepository.findById(topicid)
                .orElseThrow(() -> new AppException(ErrorCode.VOCABULARY_NOT_EXISTED));
        if (topicid != topic.getTopicId()) {
            return Response.builder()
                    .status(false)
                    .message(new AppException(ErrorCode.VOCABULARY_NOT_EXISTED))
                    .build();
        }
        vocabTopicRepository.save(topic);
        return Response.builder()
                .status(true)
                .message(topic)
                .build();
    }
    public Response DeleteVocabTopic(int topicid) {
        Vocab_topics topic = vocabTopicRepository.findById(topicid)
                .orElseThrow(() -> new AppException(ErrorCode.VOCABULARY_NOT_EXISTED));
        vocabTopicRepository.delete(topic);
        return Response.builder()
                .status(true)
                .message(topic)
                .build();
    }
}
