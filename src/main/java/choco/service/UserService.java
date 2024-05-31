/**
 * 
 */
package choco.service;

import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Optional;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.ModelAndView;

import choco.dto.UserDTO;
import choco.model.Session;
import choco.model.User;
import choco.repo.UserRepository;

/**
 * @author bhanupratapsingh
 *
 */

@Service
public class UserService {

	@Autowired
	UserRepository userRepository;

	/**
	 * It will get the session from Attribute
	 * 
	 * @param request
	 * @return
	 */
	public Session getSessionFromAttribute(HttpServletRequest request) {
		return (Session) request.getSession().getAttribute(EbookConstant.SESSION);
	}

	/**
	 * This method will check super admin role and forward if user have that role
	 * else it will forward request to role issue screen.
	 * 
	 * @param session
	 * @return
	 */
	public int superAdminRoleCheckAndForwardRequest(Session session) {
		if (session == null || isSessionExpired(session.getUsername()))
			return EbookConstant.INVALID_SESSION;

		if (!session.getRole().equalsIgnoreCase("sa,a,as,ds"))
			return EbookConstant.NOT_VALID_USER;

		return EbookConstant.VALID_USER;
	}

	/**
	 * This method will check super all role and forward if user have that role
	 * else it will forward request to role issue screen.
	 * 
	 * @param session
	 * @return
	 */
	public int sessionAndRoleCheck(Session session, int opr) {
		if (session == null || isSessionExpired(session.getUsername()))
			return EbookConstant.INVALID_SESSION;
		
		if (opr == EbookConstant.ADD_STOCK && (session.getRole().equalsIgnoreCase("sa,a,as,ds") || session.getRole().equalsIgnoreCase("a,as,ds")
				|| session.getRole().equalsIgnoreCase("as")))
			return EbookConstant.VALID_USER;
		
		if (opr == EbookConstant.DISPATCH_STOCK && (session.getRole().equalsIgnoreCase("sa,a,as,ds") || session.getRole().equalsIgnoreCase("a,as,ds")
				|| session.getRole().equalsIgnoreCase("ds")))
			return EbookConstant.VALID_USER;
		
		return EbookConstant.NOT_VALID_USER;
	}

	/**
	 * @param session
	 * @return
	 */
	public ModelAndView roleBasedForward(Session session) {

		if (session == null || isSessionExpired(session.getUsername()))
			return new ModelAndView("login", "user", new User());

		if (session.getRole().equalsIgnoreCase("sa,a,as,ds"))
			return new ModelAndView("forward:inventory");

		if (session.getRole().equalsIgnoreCase("a,as,ds"))
			return new ModelAndView("userheader");

		if (session.getRole().equalsIgnoreCase("as"))
			return new ModelAndView("forward:addStock");

		if (session.getRole().equalsIgnoreCase("ds"))
			return new ModelAndView("forward:dispatchStock");

		return new ModelAndView("roleIssue");
	}

	public User getUserById(long userId) {
		UserDTO userDto = userRepository.findById(userId);
		User user = setUser(userDto);
		return user;
	}

	public User getUserByUsername(String username) {
		UserDTO userDto = userRepository.findByUsername(username);
		if (userDto == null) {
			return null;
		}
		User user = setUser(userDto);
		return user;
	}

	public User getUserByUsernameAndIsActive(String username) {
		UserDTO userDto = userRepository.findByUsernameAndIsActive(username, EbookConstant.IS_ACTIVE);
		if (userDto == null) {
			return null;
		}
		User user = setUser(userDto);
		return user;
	}

	/**
	 * @param userDto
	 */
	private User setUser(UserDTO userDto) {
		User userModel = new User();
		userModel.setName(userDto.getName());
		userModel.setUsername(userDto.getUsername());

		byte[] password = Base64.getDecoder().decode(userDto.getPassword());
		userModel.setPassword(new String(password));

		userModel.setEmployeeId(userDto.getEmployeeId());
		userModel.setContact(userDto.getContact());
		userModel.setRole(userDto.getRole());
		userModel.setId(userDto.getId());
		userModel.setIsActive(userDto.getIsActive());
		return userModel;
	}

	public User postLogin(User user) {
		User userObj = getUserByUsernameAndIsActive(user.getUsername());
		if (userObj == null || !userObj.getPassword().equals(user.getPassword())) {
			return null;
		}
		String sessionId = SessionHandler.generateSessionId();
		SessionHandler.addSession(user.getUsername(), sessionId);
		userObj.setMessage(sessionId);
		return userObj;
	}

	/**
	 * to save the user in DB
	 * 
	 * @param user
	 */
	public void addUser(User user) {
		String password = SessionHandler.encode(user.getPassword());
		UserDTO userDto = new UserDTO();
		userDto.setName(user.getName());
		userDto.setUsername(user.getUsername());
		userDto.setPassword(password);
		userDto.setRole(user.getRole());
		userDto.setEmployeeId(user.getEmployeeId());
		userDto.setContact(user.getContact());
		userDto.setIsActive(1);
		userRepository.save(userDto);
	}

	public List<User> getAllUsers() {
		List<User> users = new ArrayList<>();
		List<UserDTO> userDtos = userRepository.findAll();
		for (UserDTO userDTO : userDtos) {
			User user = setUser(userDTO);
			String role = "";
			if (user.getRole().equals(EbookConstant.SUPER_ADMIN))
				role = EbookConstant.SUPER_ADMIN_DISPLAY;
			else if (user.getRole().equals(EbookConstant.ADMIN))
				role = EbookConstant.ADMIN_DISPLAY;
			else if (user.getRole().equals(EbookConstant.ADD_STOCK_USER))
				role = EbookConstant.ADD_STOCK_USER_DISPLAY;
			else if (user.getRole().equals(EbookConstant.DISPATCH_STOCK_USER))
				role = EbookConstant.DISPATCH_STOCK_USER_DISPLAY;

			if (user.getIsActive() == EbookConstant.IS_ACTIVE)
				user.setsIsActive("Enable");
			else
				user.setsIsActive("<b style='color:red'> Disable</b>");
			user.setRole(role);
			user.setId(userDTO.getUserId());
			users.add(user);
		}
		return users;
	}

	public void logoutUser(Session session) {
		SessionHandler.removeSession(session.getUsername());
	}

	public boolean isSessionExpired(String username) {
		if (SessionHandler.verifySession(username)) {
			return true;
		}
		return false;
	}

	public void deleteUser(String username) {
		UserDTO dto = userRepository.findByUsername(username);
		if (dto != null) {
			dto.setIsActive(EbookConstant.IN_ACTIVE);
			userRepository.save(dto);
		} else {
			throw new NullPointerException();
		}
	}

	public void editUser(User user, String username) {
		UserDTO dto = userRepository.findByUsername(username);
		if (dto != null) {
			dto.setUsername(user.getUsername());
			dto.setContact(user.getContact());
			dto.setEmployeeId(user.getEmployeeId());
			dto.setName(user.getName());
			String passoword = SessionHandler.encode(user.getPassword());
			dto.setPassword(passoword);
			dto.setRole(user.getRole());
			dto.setIsActive(EbookConstant.IS_ACTIVE);
			userRepository.save(dto);
		} else {
			throw new NullPointerException();
		}
	}

	public String checkUserById(String userId) {
		Optional<UserDTO> dto = userRepository.findById(Long.valueOf(userId));
		return dto.get().getUsername();
	}
}
