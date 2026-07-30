package kr.co.sist.day0730;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;

@Controller
public class CookieController {
	
	//1.HttpServletResponse 매개변수로 선언
	@GetMapping("/cookie")
	public String addCookie(HttpServletResponse response) {
		//2.쿠키생성
		Cookie cookieName = new Cookie("name","홍길동");
		Cookie cookieAge = new Cookie("age","25");
		
		cookieName.setMaxAge(60*60*1);
		cookieAge.setMaxAge(60*60*1);
		
		response.addCookie(cookieName);
		response.addCookie(cookieAge);
		
		return "day0730/cookieResult";
	}
	
	@GetMapping("/readCookie")
	public String readCookie(@CookieValue("name") String name,
							 @CookieValue(value="age", defaultValue="0") String age) {
		System.out.println("쿠키 = 이름 : " + name + " / 나이 : " + age);
		return "day0730/cookieResult";
	}

	@GetMapping("/removeCookie")
	public String removeCookie(@CookieValue("name") Cookie cookieName,
			@CookieValue(value="age", defaultValue="0") Cookie cookieAge) {
		cookieName.setMaxAge(0);
		cookieAge.setMaxAge(0);
		return "day0730/cookieResult";
	}
	
}
