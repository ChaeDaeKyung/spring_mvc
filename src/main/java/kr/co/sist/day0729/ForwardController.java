package kr.co.sist.day0729;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RequestMapping("/forward")
@Controller
public class ForwardController {

	@GetMapping("/menu")
	public String menu() {
		return "day0729/forwardMenu"; // ViewResolver로 간다.
	}
	
	@GetMapping("/forwardA")
	public String workA() {//name=kim&age=20
		return "forward:forwardB"; // ViewResolver를 거치지 않고 바로 dispatcherServlet으로 요청
	}
	/**
	 * 사용자가 forwardA를 요청하여 호출 될수도 이고, 직접 호출될 수 도 있다.
	 * forwardA가 먼저 호출되면 forwardA로 요청한 값들을 받아서 사용할 수 있다.
	 * @return
	 */
	@GetMapping("/forwardB")
	public String workB(String name, @RequestParam(defaultValue = "0") int age) {
		System.out.println("이름 : " + name + ", 나이 : " + age);
		return "forward:workView"; // ViewResolver를 거치지 않고 바로 dispatcherServlet으로 요청
	}
	
	/**
	 * 사용자가 forwardA를 요청하여 호출 될수도 이고, 직접 호출될 수 도 있다.
	 * @return
	 */
	@GetMapping("/workView")
	public String workC() {
		return "day0729/workView"; // ViewResolver로 요청
	}
	
	
}
