package kr.co.sist.day0728;

import java.util.Arrays;
import java.util.Enumeration;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpServletRequest;

@RequestMapping("/user")//상위 경로 설정(domain)
@Controller
public class ParamController {

	@GetMapping("/form")
	public String paramForm() {
		return "day0728/form";
	}
	
	/**
	 * HttpServletRequest를 사용하여 web parameter 값 받기
	 * @return
	 */
	@PostMapping("/paramTest")
	public String useRequest(HttpServletRequest request, Model model) {
		System.out.println("=============================="+model);
		String name=request.getParameter("name");
		String age=request.getParameter("age");
		String[] hobby=request.getParameterValues("hobby");
		//웹 파라메터를 받기
		System.out.println(name);
		System.out.println(age);
		System.out.println(Arrays.toString(hobby));
		
		//접속자의 정보
		System.out.println(request.getRemoteAddr());
		System.out.println(request.getHeader("Referer"));
//		Enumeration<String> en=request.getHeaderNames();
//		String headerName="";
//		while( en.hasMoreElements() ) {
//			headerName=en.nextElement();
//			System.out.println(headerName + " / "+ request.getHeader(headerName));
//		}
		
//		UserDataDTO udDTO=new UserDataDTO(name,Integer.parseInt(age),hobby);
		UserDataDTO udDTO=new UserDataDTO();
		udDTO.setName("테스트"); //최초 발생한 값이 중간에 변경될 수 있다.
		
		ParamService ps=new ParamService();
		ps.addUserData(udDTO);
		
		//builder pattern를 사용하면 어떤 값을 입력하는 지 명확하게 알 수 있고,
		//객체가 생성된 이후에 값을 변경 할 수 없다.
		UserData ud=UserData.builder()
				.name(name) 
				.hobby(hobby)
				.build();
		
		ps.addUserData(ud);
		
		//@builder
		UserData2 ud2=UserData2.builder()
				.name(name)
				.age(20)
				.hobby(hobby)
				.build();
		ps.addUserData(ud2);
		
		model.addAttribute("processMethod", "useRequest");
		
		return "day0728/paramResult";
	}//useRequest
	
	/**
	 * 단일형으로 web parameter 받기
	 * 주의 : HTML Form Control의 name 속성과 method parameter 명이 반드시 같아야한다.
	 * @return
	 */
	@PostMapping("/paramTest2")
	//매개변수가 기본형 형인 경우 값이 입력되지 않으면 error가 발생한다. 
	//@RequestParam(defaultValue = "0")을 사용하면 error가 발생하지 않는다.
	public String primitiveType(String name,
			@RequestParam(defaultValue = "0") int age, String[] hobby,Model model) {
		
		UserData2 ud=UserData2.builder()
				.age(age).name(name).hobby(hobby)
				.build();
		
		System.out.println(ud);
		
		model.addAttribute("processMethod", "primitiveType");
		return "day0728/paramResult";
	}
	
	/**
	 * DTO를 사용하여 web parameter 받기 : 권장.
	 * @param udDTO
	 * @param model
	 * @return
	 */
	@PostMapping("/paramTest3")
	public String useDTO(  UserDataDTO udDTO,Model model) {
		
		System.out.println(udDTO);
		
		model.addAttribute("processMethod", "DTO");
		return "day0728/paramResult";
	}
	
}
