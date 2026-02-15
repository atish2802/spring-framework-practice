package springmvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.view.RedirectView;

@Controller
public class RedirectController {
	@RequestMapping("/first")
	public RedirectView First() {
		RedirectView redirectView = new RedirectView();
		redirectView.setUrl("/second");
		return redirectView;
//		return "redirect:/second";
	}
	@RequestMapping("/second")
	public String Second() {
		 
		return "contact";
	}
}
