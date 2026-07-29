package kr.co.sist.day0729;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpServletRequest;

@RequestMapping("/send")//상위 Domain 설정
@Controller
public class SendDataController {
	@Autowired(required = false) // 자동 객체화
	private SendDataService sds;
	
	@GetMapping("/menu")
	public String menu() {
		return "day0729/menu";
	}
	
	@GetMapping("/request")
	public String useHttpServletRequest( HttpServletRequest request ) {
		
		List<String> list = sds.processData();
		
		request.setAttribute("data", list);
		request.setAttribute("msg", "HttpServletRequest 사용");
		return "day0729/sendResult";
	}
	
	@GetMapping("/model")
	public String useModel(Model model) {
		
		List<String> list = sds.processData();
		
		model.addAttribute("data", list);
		model.addAttribute("msg", "Model interface 사용");
		
		return "day0729/sendResult";
	}
	
	@GetMapping("/modelAndView")
	public ModelAndView useModelAndView() {
		ModelAndView mav = new ModelAndView();
		List<String> list = sds.processData();
		//View 명 설정
		mav.setViewName("day0729/sendResult");
		//전달할 값 설정
		mav.addObject("data", list);
		mav.addObject("msg","ModelAndView 사용");
		//객체 반환
		return mav;
	}
	
}
