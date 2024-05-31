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
import choco.service.EbookConstant;
import choco.service.UserService;

/**
 * @author bkhushwaha
 *
 */

@RestController
public class UserResource {

	@Autowired
	UserService userService;

	@GetMapping("addUser")
	public ModelAndView addUser(HttpServletRequest request) {
		int isValid = userService.superAdminRoleCheckAndForwardRequest(userService.getSessionFromAttribute(request));
		if (EbookConstant.INVALID_SESSION == isValid)
			return new ModelAndView("sessionexp");
		if (EbookConstant.NOT_VALID_USER == isValid)
			return new ModelAndView("roleIssue");
		return new ModelAndView("addUser", "user", new User());
	}

	@PostMapping("addUser")
	public ModelAndView postAddUser(HttpServletRequest request, @ModelAttribute User user) {
		User userResponse = new User();
		try {
			int isValid = userService
					.superAdminRoleCheckAndForwardRequest(userService.getSessionFromAttribute(request));
			if (EbookConstant.INVALID_SESSION == isValid)
				return new ModelAndView("sessionexp");
			if (EbookConstant.NOT_VALID_USER == isValid)
				return new ModelAndView("roleIssue");
			User userValidation = userService.getUserByUsernameAndIsActive(user.getUsername());
			if (userValidation != null) {
				user.setMessage("validation");
				return new ModelAndView("addUser", "user", user);
			}
			userService.addUser(user);
			userResponse.setMessage("success");
		} catch (Exception e) {
			userResponse.setMessage("fail");
		}
		return new ModelAndView("addUser", "user", userResponse);
	}

	@GetMapping("userList")
	public ModelAndView userList(HttpServletRequest request) {
		int isValid = userService.superAdminRoleCheckAndForwardRequest(userService.getSessionFromAttribute(request));
		if (EbookConstant.INVALID_SESSION == isValid)
			return new ModelAndView("sessionexp");
		if (EbookConstant.NOT_VALID_USER == isValid)
			return new ModelAndView("roleIssue");
		return new ModelAndView("userList", "users", userService.getAllUsers());
	}

	@GetMapping("editUser")
	public ModelAndView editUser(HttpServletRequest request) {
		int isValid = userService.superAdminRoleCheckAndForwardRequest(userService.getSessionFromAttribute(request));
		if (EbookConstant.INVALID_SESSION == isValid)
			return new ModelAndView("sessionexp");
		if (EbookConstant.NOT_VALID_USER == isValid)
			return new ModelAndView("roleIssue");
		return new ModelAndView("editUser", "user",
				userService.getUserByUsername(userService.checkUserById(request.getParameter("username"))));
	}

	@PostMapping("editUser")
	public ModelAndView postEditUser(HttpServletRequest request, @ModelAttribute User user) {
		try {
			int isValid = userService
					.superAdminRoleCheckAndForwardRequest(userService.getSessionFromAttribute(request));
			if (EbookConstant.INVALID_SESSION == isValid)
				return new ModelAndView("sessionexp");
			if (EbookConstant.NOT_VALID_USER == isValid)
				return new ModelAndView("roleIssue");
			userService.editUser(user, request.getParameter("key"));
			user.setMessage("success");
		} catch (Exception e) {
			user.setMessage("fail");
		}
		return new ModelAndView("editUser", "user", user);
	}

	@GetMapping("deleteUser")
	public ModelAndView deleteUser(HttpServletRequest request) {
		Session session = userService.getSessionFromAttribute(request);
		int isValid = userService.superAdminRoleCheckAndForwardRequest(session);
		if (EbookConstant.INVALID_SESSION == isValid)
			return new ModelAndView("sessionexp");
		if (EbookConstant.NOT_VALID_USER == isValid)
			return new ModelAndView("roleIssue");
		String username = userService.checkUserById(request.getParameter("username"));
		if (session.getUsername().equalsIgnoreCase(username))
			return new ModelAndView("redirect:userList?key=msg");

		userService.deleteUser(username);
		return new ModelAndView("forward:userList");
	}
}
