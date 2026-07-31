package kr.co.sist.day0731;

public class NotImageException extends Exception {

	public NotImageException() {
		super("이미지가 아닙니다.");
	}
	public NotImageException(String msg) {
		super(msg);
	}
	
}
