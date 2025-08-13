package springmvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class InterceptorController {

	
	@RequestMapping("/hello")
	public String hello() {
		
		
		return "hello";
	}
	
	@RequestMapping("/welcome")
	public String welcome(@RequestParam("user") String name,Model a) {
		
		System.out.println(name);
		a.addAttribute("name",name);
		
		return "welcome";
	}
}
