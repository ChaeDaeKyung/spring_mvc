package kr.co.sist.day0730;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.servlet.http.HttpSession;

@Controller
public class SessionController {
	
	@GetMapping("/session")
	//HttpSession을 매개변수로 선언
	public String setData(HttpSession session) {
		//2.생존 시간 설정
		// application.properties에 설정이 되어있어서 따로 설정할 필요없다.
		//session.setMaxInactiveInterval(600);
		//3.값 설정
		session.setAttribute("name", "홍길동");
		session.setAttribute("addr", "서울시 강남구 대치동");
		
		return "day0730/sessionResult";
	}
	
	@GetMapping("/useSessionValue")
	public String getData(HttpSession session) {
		//session에 할당된 값 얻기
		System.out.println("=====/useSessionValue======"+session.getAttribute("name")+ " / " + session.getAttribute("addr")+"===========================");
		return "day0730/sessionResult2";
	}

	@GetMapping("/removeSession")
	public String removeData(HttpSession session) {
		session.removeAttribute("name");
		session.removeAttribute("addr");
		session.invalidate();
		return "day0730/sessionResult2";
	}
	
	//다른 Controller에 존재하는 sessionAttributes의 값은 사용할 수 없다.
	@GetMapping("/getSessionAttribute")
	public String getSessionAttribute(HttpSession session, Model model) {
		System.out.println("sessionAttributes로 설정한 값 HttpSession으로 얻기 : " + session.getAttribute("name")+ " / " + session.getAttribute("age"));
		System.out.println("sessionAttributes로 설정한 값 Model로 얻기 : " + model.getAttribute("name")+ " / " + model.getAttribute("age"));
		
		return "day0730/sessionResult2";
	}
}
