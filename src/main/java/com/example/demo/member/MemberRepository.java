package com.example.demo.member;

import java.util.List;

public interface MemberRepository {

    void save(Member member);

    List<Member> findAll();
}
