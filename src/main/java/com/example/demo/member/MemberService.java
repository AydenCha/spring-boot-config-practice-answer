package com.example.demo.member;

import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

// 비즈니스 로직을 담은 클래스이므로 @Service를 붙여 Bean으로 등록합니다.
@Service
public class MemberService {

    private static final Logger log = LoggerFactory.getLogger(MemberService.class);

    private final MemberRepository memberRepository;
    private long sequence = 0L;

    // 생성자가 하나뿐이므로 Spring이 MemberRepository 타입의 Bean(MemoryMemberRepository)을 찾아 넣어 줍니다.
    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    public Member join(String name) {
        log.debug("[MemberService] 회원 저장을 시작합니다. 이름: {}", name);
        Member member = new Member(++sequence, name);
        memberRepository.save(member);
        log.info("[MemberService] 회원 가입이 끝났습니다. {}", member);
        return member;
    }

    public List<Member> findAll() {
        return memberRepository.findAll();
    }
}
