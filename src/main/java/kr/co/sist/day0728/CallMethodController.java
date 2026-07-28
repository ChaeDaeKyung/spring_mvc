package kr.co.sist.day0728;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import static org.springframework.web.bind.annotation.RequestMethod.GET;
import static org.springframework.web.bind.annotation.RequestMethod.POST;

@Controller
public class CallMethodController {

    @GetMapping("/get")
    public String getTest() {
        System.out.println("get 방식 요청");
        return "day0728/get"; // WEB-INF/views/get.jsp
    }

    @PostMapping("/post")
    public String postTest() {
        System.out.println("post 방식 요청");
        return "day0728/post";
    }

    // @GetMapping("/getPost")
    // @PostMapping("/getPost")
    @RequestMapping(value = "/getPost", method = {POST, GET})
    public String getPostTest() {
        System.out.println("post 방식 요청");
        return "day0728/getPost";
    }

}
