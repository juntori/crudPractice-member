package com.example.member.dto;

import lombok.Getter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
public class MemberCreateResponse {
    private final Long id;
    private final String name;
    private final int age;
    private final LocalDateTime createdAt;
    private final LocalDateTime modifiedAt;

    public MemberCreateResponse(Long id, String name, int age, LocalDateTime createdAt, LocalDateTime modifiedAt) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.createdAt = createdAt;
        this.modifiedAt = modifiedAt;
    }
}
