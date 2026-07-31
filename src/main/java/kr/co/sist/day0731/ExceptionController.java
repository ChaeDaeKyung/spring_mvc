package kr.co.sist.day0731;

import java.util.Random;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class ExceptionController {
	
	@GetMapping("/exception")
	public String work(int age) {
		
		// service > DAO : DAO에서 예외가 throws 되면 service에서 try catch로 처리한다.
		// service에서 예외가 throws되면 Controller의 method에서 try catch로 처리한다.
		// Controller method에서 예외가 throws되면 Main Controller인 Dispatcher Servlet이 처리한다.
		
		return "day0731/workResult";
	}
	
	//1.excptionHandler 정의
	@ExceptionHandler(IllegalStateException.class)
	//2.ModelAndView가 반환형이고, 발생된 예외를 매개변수로 받는 method 정의
	public ModelAndView exception( IllegalStateException ise ) {
		ise.printStackTrace();
		//3. ModelAndView 생성하고, View명과 에러를 보여주는 페이지에서 제공할 메시지 설정.
		ModelAndView mav = new ModelAndView();
		mav.setViewName("day0731/error");
		
		mav.addObject("msg", "죄송쓰. 좀있다 다시 시도 하셈");
		mav.addObject("iseMsg", ise.toString());
		
		//4. return
		return mav;
	}
	
}
