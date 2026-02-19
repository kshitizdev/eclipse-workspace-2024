package in.sp.main;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class MyController {
	
	@RequestMapping(value="helloPage", method=RequestMethod.GET)
	public ModelAndView openHelloPage() {
		System.out.println("open hello page() method executed");
		ModelAndView mav = new ModelAndView();
		mav.setViewName("Hello");
		return mav;
	}
	
	@RequestMapping(value="aboutUs", method=RequestMethod.GET)
	public String openAboutUsPage() {
		return "about-us";
	}

}
