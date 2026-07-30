package kr.co.sist.day0730;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class IncludeController {
	
	@GetMapping("/include")
	public String testInclude() {
		
		return "day0730/include";
	}
	
	@GetMapping("/footer")
	public String footer() {
		return "/fragments/footer";
	}
	
}
