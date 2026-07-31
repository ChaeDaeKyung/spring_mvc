package kr.co.sist.day0731;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.UUID;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

@RequestMapping("/file")
@Controller
public class FileUploadController {
	
	@GetMapping("/uploadForm")
	public String uploadForm() {
		
		return "day0731/uploadForm";
	}
	
	@PostMapping("/fileProcess")
	public String uploadProcess(@RequestParam("upFile") MultipartFile mf, FileDTO fDTO, Model model) throws FileNotFoundException, NotImageException {
		//파일 정보 확인
//		System.out.println("===================== 파일 크기 : " + mf.getSize());
//		System.out.println("===================== MIME-TYPES : " + mf.getContentType());
//		System.out.println("===================== 원본 파일명 : " + mf.getOriginalFilename());
		
		String mimeType = mf.getContentType();
		if(mf.isEmpty()) {
			throw new FileNotFoundException("파일을 선택하여주세요");
		}
		if(!mimeType.startsWith("image")) {
			throw new NotImageException("업로드는 이미지만 가능");
		}
		
		//원본 파일명
		String fileName = mf.getOriginalFilename();
		String ext = fileName.substring(fileName.lastIndexOf("."));
		String tempName = UUID.randomUUID().toString().replaceAll("-", "")+ext;
		
		fDTO.setUpFileName(tempName);
		fDTO.setFileSize(mf.getSize());
		fDTO.setContentType(mf.getContentType());
		model.addAttribute("uploadData", fDTO);
		System.out.println("==========================fDTO : "+fDTO);
		//저장 FIle 생성
		File saveFile = new File("C:/Dev/workspace/spring_mvc/src/main/resources/static/upload/"+tempName);
		//File saveFile = new File("C:/spring/upload/"+tempName);
		try {
			mf.transferTo(saveFile);
		} catch (IllegalStateException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		return "day0731/uploadResult";
	}
	
	@GetMapping("fileView")
	public String fileView(@RequestParam("img") String imgURL, Model model) {
		model.addAttribute("imgURL", imgURL);
		
		return "day0731/fileView";
	}
	
	@ExceptionHandler(Exception.class)
	public ModelAndView fileException(Exception e) {
		e.printStackTrace();
		ModelAndView mav = new ModelAndView("day0731/uploadErr");
		mav.addObject("msg", e.getMessage());
		return mav;
	}
	
}
