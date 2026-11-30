package com.example.demo;

import com.example.demo.member.MemberService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		// run()은 시작이 끝난 컨테이너(ApplicationContext)를 돌려줍니다.
		ConfigurableApplicationContext context = SpringApplication.run(DemoApplication.class, args);

		// new로 직접 만들지 않고, Spring이 만들어 둔 MemberService Bean을 컨테이너에서 꺼냅니다.
		MemberService memberService = context.getBean(MemberService.class);
		memberService.join("홍길동");
		memberService.join("김민지");
		System.out.println("[회원 목록] " + memberService.findAll());
	}

}
