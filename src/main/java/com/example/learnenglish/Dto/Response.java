package com.example.learnenglish.Dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Response<T> {
    public Boolean status;
    public T message;
}
