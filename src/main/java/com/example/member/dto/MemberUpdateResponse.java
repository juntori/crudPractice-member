package com.example.member.dto;

import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class MemberUpdateResponse {
    private final Long id;
    private final String name;
    private final int age;
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt;

    public MemberUpdateResponse(Long id, String name, int age, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }
}
