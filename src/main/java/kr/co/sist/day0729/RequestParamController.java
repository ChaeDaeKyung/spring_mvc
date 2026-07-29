package kr.co.sist.day0729;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RequestMapping("param")
@Controller
public class RequestParamController {
	
	@GetMapping("/requestParam")
	public String paramForm() {
		return "day0729/paramForm";
	}
	@PostMapping("/requestParamProcess")
	public String paramForm(@RequestParam(defaultValue = "none") String name,
							@RequestParam(value="age", defaultValue="0") int myAge,
							@RequestParam(defaultValue = "none") String addr) {
		System.out.println(name + " / " + myAge + " / " + addr);
		return "day0729/paramFormResult";
//		return "requestParam";
	}
	
}
