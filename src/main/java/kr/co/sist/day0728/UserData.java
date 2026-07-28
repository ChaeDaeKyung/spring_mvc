package kr.co.sist.day0728;

import java.util.Arrays;

/**
 * Biulder Pattern을 도입하여 데이터를 저장하는 클래스
 */
public class UserData {
	private String name;
	private int age;
	private String[] hobby;
	
	/**
	 * builder class가 사용할 생성자
	 * @param name
	 * @param age
	 * @param hobby
	 */
	private UserData(String name, int age, String[] hobby) { 
		this.name = name;
		this.age = age;
		this.hobby = hobby;
	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public String[] getHobby() {
		return hobby;
	}
	
	public static UserDataBuilder builder() {
		return new UserDataBuilder();
	}
	////////////////////////////////////////////////////////////
	//inner class///////////////////////////////////////////////
	////////////////////////////////////////////////////////////
	public static class UserDataBuilder{
		private String name;
		private int age;
		private String[] hobby;
		
		public UserDataBuilder name(String name) {
			this.name = name;
			return this;
		}
		
		public UserDataBuilder age(int age) {
			this.age = age;
			return this;
		}
		
		public UserDataBuilder hobby(String[] hobby) {
			this.hobby = hobby;
			return this;
		}
		
		public UserData build() {
			return new UserData(name, age, hobby);
		}
		
	}
	//////////////////////////////////////////////////////////////
	/// inner class
	/////////////////////////////////////////////////////////////

	@Override
	public String toString() {
		return "UserData [name=" + name + ", age=" + age + ", hobby=" + Arrays.toString(hobby) + "]";
	}
	
}
