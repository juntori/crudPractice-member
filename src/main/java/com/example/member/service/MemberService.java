package com.example.member.service;

import com.example.member.dto.*;
import com.example.member.entity.Member;
import com.example.member.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MemberService {
    private final MemberRepository memberRepository;

    public MemberCreateResponse create(MemberCreateRequest request) {
        Member member = new Member(request.getName(), request.getAge());
        memberRepository.save(member);
        return new MemberCreateResponse(
                member.getId(),
                member.getName(),
                member.getAge(),
                member.getCreatedAt(),
                member.getModifiedAt()
        );
    }

    public List<MemberGetResponse> getAll() {
        List<Member> members = memberRepository.findAll();
        List<MemberGetResponse> dtos = new ArrayList<>();
        for (Member member : members) {
            MemberGetResponse dto = new MemberGetResponse(
                    member.getId(),
                    member.getName(),
                    member.getAge(),
                    member.getCreatedAt(),
                    member.getModifiedAt()
            );
            dtos.add(dto);
        }
        return dtos;
    }

    public MemberGetResponse getOne(Long memberId) {
        Member member = memberRepository.findById(memberId).orElseThrow(
                () -> new IllegalStateException("찾는 멤버가 없습니다.")
        );
        return new MemberGetResponse(
                member.getId(),
                member.getName(),
                member.getAge(),
                member.getCreatedAt(),
                member.getModifiedAt()
        );
    }

    public MemberUpdateResponse update(Long memberId, MemberUpdateRequest request) {
        Member member = memberRepository.findById(memberId).orElseThrow(
                () -> new IllegalStateException("수정할 멤버가 없습니다.")
        );
        member.update(request.getName(), request.getAge());
        memberRepository.saveAndFlush(member);
        return new MemberUpdateResponse(
                member.getId(),
                member.getName(),
                member.getAge(),
                member.getCreatedAt(),
                member.getModifiedAt()
        );
    }

    public void delete(Long memberId) {
        boolean exists = memberRepository.existsById(memberId);
        if (!exists) {
            throw new IllegalStateException("삭제할 멤버가 없습니다.");
        }
        memberRepository.deleteById(memberId);
    }
}
