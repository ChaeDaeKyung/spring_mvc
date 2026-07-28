package kr.co.sist.day0728;

import java.util.Arrays;
import java.util.Enumeration;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class ParamController  {
	
	@GetMapping("user/form")
	public String paramform() {
		return "day0728/form";
	}
	
	/**
	 * HttpServletRequest를 사용하여 web parameter 값을 받기
	 * @return
	 */
	@PostMapping("user/paramTest")
	public String useRequest(HttpServletRequest request) {
		String name = request.getParameter("name");
		String age = request.getParameter("age");
		String[] hobby = request.getParameterValues("hobby");
		
		//web parameter
		System.out.println(name);
		System.out.println(age);
		System.out.println(Arrays.toString(hobby));
		
		//ip 받기 접속자의 정보
		System.out.println(request.getHeader("Referer"));
//		System.out.println("IP : "+request.getRemoteAddr());
//		Enumeration<String> en = request.getHeaderNames();
//		String headerName = "";
//		
//		while(en.hasMoreElements()) {
//			headerName = en.nextElement();
//			System.out.println(headerName+" / "+request.getHeader(headerName));
//		}
		
		UserDataDTO udDTO = new UserDataDTO(name, Integer.parseInt(age),hobby);
		udDTO.setName("테스트");// 최초발생한 값이 중간에 변경될 수 잇다.
		
		ParamService ps = new ParamService();
		ps.addUserData(udDTO);
		
		// builder pattern을 사용하면 어떤 값을 입력하는지 명확하게 알 수 있고,
		// 객체가 생성된 후에 값을 변경 할 수 없다.
		UserData ud = UserData.builder()
				.name(name)
				.age(Integer.parseInt(age))
				.hobby(hobby)
						.build();
		
		//@builder
		UserData2 ud2 = UserData2.builder()
				.name("이름이다")
				.age(20)
				.hobby(hobby)
				.build();
		
		ps.addUserData(ud);
		ps.addUserData(ud2);
		
		return "day0728/paramResult";
	}
	
}
