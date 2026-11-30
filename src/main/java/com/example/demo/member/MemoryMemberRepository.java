package com.example.demo.member;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;

// 데이터를 보관하는 클래스이므로 @Repository를 붙여 Bean으로 등록합니다.
@Repository
public class MemoryMemberRepository implements MemberRepository {

    private final List<Member> store = new ArrayList<>();

    @Override
    public void save(Member member) {
        store.add(member);
    }

    @Override
    public List<Member> findAll() {
        return List.copyOf(store);
    }
}
