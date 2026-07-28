package kr.co.sist.day0728;

public class ParamService {
	public void addUserData(UserDataDTO udDTO) {
		System.out.println("업무처리 : "+udDTO);
	}
	public void addUserData(UserData ud) {
		System.out.println("builder pattern 업무처리 : "+ud);
	}
	public void addUserData(UserData2 ud) {
		System.out.println("lombok @builder pattern 업무처리 : "+ud);
	}
	
}
