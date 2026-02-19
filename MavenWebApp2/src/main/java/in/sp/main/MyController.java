package in.sp.main;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import in.sp.beans.User;
import jakarta.servlet.http.HttpServletRequest;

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
	
	@RequestMapping(value="myForm", method=RequestMethod.GET)
	public String openMyFormPage() {
		return "my-Form";
	}
	
//	@RequestMapping(value="submitForm", method=RequestMethod.POST)
//	public String handleMyForm(HttpServletRequest req ) {
//		
//		String myname = req.getParameter("name1");
//		String myemail = req.getParameter("email1");
//		String myphone = req.getParameter("phoneno1");
//		
//		System.out.println("Name: "+ myname);
//		System.out.println("email: "+ myemail);
//		System.out.println("phone no: "+ myphone);
//		
//		return "profile";
//	}
	
	@RequestMapping(value="submitForm", method=RequestMethod.POST)
	public String handleMyForm(@RequestParam("name1") String myname, 
			@RequestParam("email1") String myemail, 
			@RequestParam("phoneno1") String myphoneno,
			Model model) {
		
		System.out.println("Name: "+ myname);
		System.out.println("email: "+ myemail);
		System.out.println("phone no: "+ myphoneno);
		
		model.addAttribute("model_name", myname);
		model.addAttribute("model_email", myemail);
		model.addAttribute("model_number", myphoneno);
		
		
		return "profile";
	}
	
//	@RequestMapping(value="submitForm", method=RequestMethod.POST)
//	public String handleMyForm(@RequestParam("name1") String myname, 
//			@RequestParam("email1") String myemail, 
//			@RequestParam("phoneno1") String myphoneno,
//			Model model) {
//		
//		System.out.println("Name: "+ myname);
//		System.out.println("email: "+ myemail);
//		System.out.println("phone no: "+ myphoneno);
//		
//		User user = new User();
//		user.setName(myname);
//		user.setEmail(myemail);
//		user.setPhoneno(myphoneno);
//		
//		model.addAttribute("model_user", user);
//		
////		user object me data store krke send krdia
//		
//		
//		return "profile";
//	}
	
//	@RequestMapping(value="submitForm", method=RequestMethod.POST)
//	public String handleMyForm(@ModelAttribute("model_user") User user) {
//		
//		System.out.println("Name: "+ user.getName());
//		System.out.println("email: "+ user.getEmail());
//		System.out.println("phone no: "+ user.getPhoneno());
//		
//		
//		
//		
//		return "profile";
//	}


}
