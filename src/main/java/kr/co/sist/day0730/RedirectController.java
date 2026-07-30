package kr.co.sist.day0730;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class RedirectController {
	
	@GetMapping("redirect")
	public String redirectTest() {
		
		// viewResolver를 거치게된다. => prefix (WEB-INF/views) + error.html + suffix(.jsp) 가 붙어서 나온다.
		// DispatcherServlet을 사용하여 HTML로 이동하게 된다.
		//return "error.html";
		
		// DispatcherServlet을 사용하지 않고 이동한다.
		// forward 방식으로 HTML로 이동 할때
		// URL이 변경되지 않고 (데이터 처리와 View페이지를 분리)
		// return "forward:/error.html";
		
		// redirect 방식으로 HTML로 이동 할때
		// URL이 변경된다. (이전 페이지의 데이터를 보여줄 필요가 없다.)
		//	=> redirect로 직접 HTML을 호출
		return "redirect:/error.html";
	}
	
}
