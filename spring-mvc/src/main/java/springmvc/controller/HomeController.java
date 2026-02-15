package springmvc.controller;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class HomeController {
	
	//This is using Model 
	
	@RequestMapping("/home")
	public String home(Model model) {
		System.out.println("This is home page");
		
		model.addAttribute("name", "Kedar");
		
		model.addAttribute("id",111);
		
		
		List<String> friends = new ArrayList<String> () ;
		
		friends.add("Bhavesh");
		friends.add("Jayesh");
		friends.add("Subhash");
		friends.add("Rupesh");
		friends.add("Pratik");
		friends.add("Uttam");
		
		model.addAttribute("f", friends);
		
		return "index";
	}
	
	//This is using ModelAndView
	
	@RequestMapping("/about")
	public ModelAndView about() {
		
		System.out.println("This is about page !");
		
		ModelAndView modelAndView = new ModelAndView();
		
		modelAndView.addObject("name", "Atish Kedar");
		
		modelAndView.addObject("id" , 1234);
	
		modelAndView.setViewName("about");
		
		
		List<Integer> number = new ArrayList<Integer>();
		
		number.add(12);
		number.add(14);
		number.add(16);
		number.add(18);
		number.add(20);
		
		modelAndView.addObject("number" , number);
		
		return modelAndView;
	}
	
	//Model and View 
	@RequestMapping("/help")
	public ModelAndView help() {
		
		ModelAndView modelAndView = new ModelAndView();
		
		LocalDateTime now = LocalDateTime.now();
		
		System.out.println("This is help Service page ");
		
		//data setting 
		modelAndView.addObject("name","Atish");
		
		modelAndView.addObject("id", 121);
		
		modelAndView.addObject("time", now);
		
		//view name setting same as return method 
		modelAndView.setViewName("help");
		
		
		
		return modelAndView;
	}
}
