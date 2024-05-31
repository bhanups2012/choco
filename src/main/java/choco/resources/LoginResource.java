/**
 * 
 */
package choco.resources;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import choco.model.Session;
import choco.model.User;
import choco.service.ProductService;
import choco.service.UserService;

/**
 * @author bkhushwaha 26/06/2023
 */

@RestController
public class LoginResource {

	@Autowired
	UserService service;

	@Autowired
	ProductService productService;

	@Autowired
	UserService userService;

	@GetMapping("/")
	public ModelAndView preLogin(HttpServletRequest request) {
		productService.getMainProductList();
		productService.getSubProductList();
		Session session = userService.getSessionFromAttribute(request);
		return userService.roleBasedForward(session);
	}

	@GetMapping("login")
	public ModelAndView login() {
		return new ModelAndView("forward:/");
	}
	
	@PostMapping("login")
	public ModelAndView postLogin(HttpServletRequest request, @ModelAttribute User user) {
		User userObj = service.postLogin(user);
		if (userObj == null) {
			user.setMessage("Username and password is incorrect!!");
			return new ModelAndView("login", "user", user);
		}
		Session session = new Session();
		session.setUsername(userObj.getUsername());
		session.setRole(userObj.getRole());
		session.setUserId((int)userObj.getId());
		request.getSession().setAttribute("session", session);
		return userService.roleBasedForward(session);
	}

	@GetMapping("logout")
	public ModelAndView logout(HttpServletRequest request) {
		Session session = (Session) request.getSession().getAttribute("session");
		if (session == null || service.isSessionExpired(session.getUsername())) {
			return new ModelAndView("forward:/");
		}
		request.getSession().removeAttribute("session");
		service.logoutUser(session);
		session = null;
		return new ModelAndView("login", "user", new User());
	}
}
