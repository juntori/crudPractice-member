package com.example.member.controller;

import com.example.member.dto.*;
import com.example.member.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class MemberController {
    private final MemberService memberService;

    @PostMapping("/members")
    public ResponseEntity<MemberCreateResponse> createMember(
            @RequestBody MemberCreateRequest request
    ) {
        return ResponseEntity.ok(memberService.create(request));
    }

    @GetMapping("/members")
    public ResponseEntity<List<MemberGetResponse>> getAll(){
        return ResponseEntity.ok(memberService.getAll());
    }

    @GetMapping("/members/{memberId}")
    public ResponseEntity<MemberGetResponse> getOne(
            @PathVariable Long memberId
    ){
        return ResponseEntity.ok(memberService.getOne(memberId));
    }

    @PutMapping("/members/{memberId}")
    public ResponseEntity<MemberUpdateResponse> updateMember(
            @PathVariable Long memberId,
            @RequestBody MemberUpdateRequest request
    ) {
       return ResponseEntity.ok(memberService.update(memberId, request));
    }

    @DeleteMapping("/members/{memberId")
    public void deleteMember(Long memberId){
        memberService.delete(memberId);
    }
}
