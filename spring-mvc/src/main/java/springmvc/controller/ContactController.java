package springmvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import springmvc.entity.User;

@Controller
public class ContactController {

	 public String handleForm(@RequestParam("email") String email ,
			  				  @RequestParam("name") String name ,
			  				  @RequestParam("password") String password , Model model) {
			  
			  //This is can be one way to avoid multiple model use which is used below V to use this you also have to add user.field name in every field of jsp fiel
			 //User user = new User(); //user.setName(name); //user.setEmail(email);
			 //user.setPassword(password); //model.addAttribute("user", user);
			 
			 
			 System.out.println("Name is "+name); System.out.println("Email is "+email);
			 System.out.println("Password is "+password);
			 
			 
			  //model.addAttribute("name", name); //model.addAttribute("email", email);
			  //model.addAttribute("password", password);
			  
			  return "success"; }
	
	
	
	//This is the example of ModuleAttribute 
//	@RequestMapping("/contact")
//	public String showView() {
//
//		return "contact";
//	}
//
//	@RequestMapping(path = "/processform", method = RequestMethod.POST)
//	public String handleForm(@ModelAttribute User user, Model model) {
//
//		return "success";
//	}
	
	
}


 
