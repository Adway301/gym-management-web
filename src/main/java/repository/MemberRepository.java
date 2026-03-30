package com.adway.gymmanagementweb.repository;

import com.adway.gymmanagementweb.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;


public interface MemberRepository extends JpaRepository<Member, Integer> {
    List<Member> findByNameContaining(String name);

}

