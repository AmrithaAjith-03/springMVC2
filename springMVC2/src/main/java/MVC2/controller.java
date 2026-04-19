package MVC2;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class controller 
{
	@GetMapping("/find")
	public ModelAndView MVO()
	{
		System.out.println("hello world");
		ModelAndView mv2=new ModelAndView();
		mv2.setViewName("new");
		return mv2;
	}

}
