package springmvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.view.RedirectView;

@Controller
public class ReController {

	@RequestMapping("/one")
	public String one() {
	System.out.println("this is one handler");
		
	return "redirect:/enjoy";   //this is one way to redirect from one to another view/controller
		
	}
	
	
	
	
//	@RequestMapping("/one")
//	public RedirectView one() {
//	System.out.println("this is one handler");
//	RedirectView re=new RedirectView();
//	                              //this is another way to redirect from one to another view/controller
//	re.setUrl("enjoy");
//	
//	return re;  
//		
//	}
	
	@RequestMapping("/enjoy")
	public String two() {
		System.out.println("this is two handler[enjoy]");
	return "";
		
	}
}
