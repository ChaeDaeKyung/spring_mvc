package kr.co.sist.day0729;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service // 자동으로 싱글톤으로 만들어준
public class SendDataService {

	public List<String> processData() {
		List<String> list = new ArrayList<String>();
		
		list.add("Java SE");
		list.add("Oracle DBMS");
		list.add("JDBC");
		list.add("HTML,CSS,JavaScript");
		list.add("Servlet/JSP");
		list.add("JSON,XML,AJAX");
		list.add("MyBatis");
		list.add("Spring");
		
		return list;
	}
	
}
