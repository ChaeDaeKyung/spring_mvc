package kr.co.sist.day0728;

import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

@Getter
@Builder // builder pattern 으로 class 생성
@ToString

public class UserData2 {
	private String name;
	private int age;
	private String[] hobby;
}
