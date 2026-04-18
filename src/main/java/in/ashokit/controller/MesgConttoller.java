package in.ashokit.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class MesgConttoller {

	@GetMapping("/welcome")
  public  ModelAndView getWelcomeMSg() {
  
 ModelAndView mav= new ModelAndView();
 
 mav.addObject("msg " , "welcome to company");
 mav.setViewName("msg");
 
 return mav;
}
	
	@GetMapping("/greet")
	public ModelAndView getMSg() {
		ModelAndView mav= new ModelAndView();
				
	    mav.addObject("msg","good evening");
	    mav.setViewName("message");
	    
	    return mav;
	    
	}
	
	  
}  
	

