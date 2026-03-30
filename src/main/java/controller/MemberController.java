package com.adway.gymmanagementweb.controller;

import com.adway.gymmanagementweb.entity.Member;
import com.adway.gymmanagementweb.repository.MemberRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/members")
public class MemberController {

    private final MemberRepository memberRepository;

    public MemberController(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    @GetMapping
    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    @PostMapping
    public Member addMember(@RequestBody Member member) {
        return memberRepository.save(member);
    }

    @PutMapping("/{id}")
    public Member updateMember(@PathVariable Integer id, @RequestBody Member updatedMember) {

        Member member = memberRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Member not found"));

        member.setName(updatedMember.getName());
        member.setAge(updatedMember.getAge());
        member.setPhone(updatedMember.getPhone());
        member.setMembershipType(updatedMember.getMembershipType());

        return memberRepository.save(member);
    }

    @DeleteMapping("/{id}")
    public String deleteMember(@PathVariable Integer id) {

        memberRepository.deleteById(id);

        return "Member deleted successfully";
    }

    @GetMapping("/search")
    public List<Member> searchMember(@RequestParam String name) {
        return memberRepository.findByNameContaining(name);
    }



}
