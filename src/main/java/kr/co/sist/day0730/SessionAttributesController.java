package kr.co.sist.day0730;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;

import jakarta.servlet.http.HttpSession;

@Controller
@SessionAttributes({"name","age"})
public class SessionAttributesController {
	
	@GetMapping("session2")
	public String workPart(Model model) {
		model.addAttribute("name", "홍길동");
		return "day0730/workPartResult";
	}

	@GetMapping("workPart2")
	public String workPart2(Model model) {
		model.addAttribute("age", 20);//request에만 들어간다.
		return "day0730/workPartResult2";
	}
	
	@GetMapping("workResult")
	public String workPartResult(Model model) {
		String name = (String) model.getAttribute("name");
		int age = (int) model.getAttribute("age");
		//String age = String.valueOf(model.getAttribute("age"));
		System.out.println("이름 : " + name + " / 나이 : " + age);
		return "day0730/workPartResult3";
	}
	
	@GetMapping("removeData")
	public String removeData(SessionStatus ss) {
		System.out.println( "완료전 : "+ ss.isComplete() );
		ss.setComplete();
		System.out.println( "완료후 : "+ ss.isComplete() );
		return "day0730/workPartResult3";
	}

	@GetMapping("removeData2")
	public String removeData(HttpSession session) {
		session.removeAttribute("name");
		session.removeAttribute("age");
		session.invalidate();
		return "day0730/workPartResult3";
	}
	
	
	
}
