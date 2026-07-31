package kr.co.sist.day0731;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString

public class FileDTO {

	private String uploader;
	private int age;
	private long fileSize;
	private String upFileName;
	private String contentType;
	
}
