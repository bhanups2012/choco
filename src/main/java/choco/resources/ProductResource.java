/**
 * 
 */
package choco.resources;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.servlet.ModelAndView;

import choco.model.AddOrDispatchList;
import choco.model.Inventory;
import choco.model.ProductStock;
import choco.model.Session;
import choco.model.SubProduct;
import choco.service.EbookConstant;
import choco.service.ProductService;
import choco.service.UserService;
import choco.service.exception.DeleteRecordException;
import choco.service.exception.PackageUnitException;

/**
 * @author bkhushwaha
 *
 */

@RestController
@SessionAttributes("session")
public class ProductResource {

	private static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

	@Autowired
	UserService userService;

	@Autowired
	ProductService productService;

	@GetMapping("inventory")
	public ModelAndView inventory(HttpServletRequest request) {
		int isValid = userService.superAdminRoleCheckAndForwardRequest(userService.getSessionFromAttribute(request));

		if (EbookConstant.INVALID_SESSION == isValid)
			return new ModelAndView("sessionexp");

		if (EbookConstant.NOT_VALID_USER == isValid)
			return new ModelAndView("roleIssue");

		ProductStock productStockObj = new ProductStock();
		productStockObj.setProducts(productService.getMainProductList());
		return new ModelAndView("inventory", "productStock", productStockObj);
	}

	@PostMapping("inventory")
	public ModelAndView postInventory(HttpServletRequest request) {
		int isValid = userService.superAdminRoleCheckAndForwardRequest(userService.getSessionFromAttribute(request));
		if (EbookConstant.INVALID_SESSION == isValid)
			return new ModelAndView("sessionexp");
		if (EbookConstant.NOT_VALID_USER == isValid)
			return new ModelAndView("roleIssue");
		ProductStock productStockObj = new ProductStock();
		productStockObj.setProducts(productService.getMainProductList());
		return new ModelAndView("inventory", "productStock", productStockObj);
	}
 
	@GetMapping("addStock")
	public ModelAndView addStock(HttpServletRequest request) {

		int isValid = userService.sessionAndRoleCheck(userService.getSessionFromAttribute(request),
				EbookConstant.ADD_STOCK);
		if (EbookConstant.INVALID_SESSION == isValid)
			return new ModelAndView("sessionexp");
		if (EbookConstant.NOT_VALID_USER == isValid)
			return new ModelAndView("roleIssue");
		ProductStock productStock = new ProductStock();
		productStock.setProducts(productService.getMainProductList());
		productStock.setSubProducts(productService.getSubProductList());
		productStock.setDate(LocalDateTime.now().format(formatter));
		return new ModelAndView("addStock", "productStock", productStock);

	}

	@PostMapping("addStock")
	public ModelAndView postAddStock(HttpServletRequest request, @ModelAttribute ProductStock productStock) {
		ProductStock productStockObj = new ProductStock();
		productStockObj.setProducts(productService.getMainProductList());
		productStockObj.setSubProducts(productService.getSubProductList());
		productStockObj.setDate(LocalDateTime.now().format(formatter));
		try {
			Session session = userService.getSessionFromAttribute(request);
			int isValid = userService.sessionAndRoleCheck(userService.getSessionFromAttribute(request),
					EbookConstant.ADD_STOCK);
			if (EbookConstant.INVALID_SESSION == isValid)
				return new ModelAndView("sessionexp");
			if (EbookConstant.NOT_VALID_USER == isValid)
				return new ModelAndView("roleIssue");

			if (productStock.getPackageType() != null) {
				productService.addDispatchTableCleanUp();
				productService.addDispatchProductStock(productStock, session.getUsername(), EbookConstant.ADD_STOCK,
						session.getUserId());
				productStockObj.setMessage("success");
			}
		} catch (Exception e) {
			productStockObj.setMessage("fail");
			productStockObj.setPackageType(productStock.getPackageType());
			productStockObj.setTotalPackageCount(productStock.getTotalPackageCount());
			productStockObj.setNote(productStock.getNote());
		}
		return new ModelAndView("addStock", "productStock", productStockObj);
	}

	@GetMapping("dispatchStock")
	public ModelAndView dispatchStock(HttpServletRequest request) {
		int isValid = userService.sessionAndRoleCheck(userService.getSessionFromAttribute(request),
				EbookConstant.DISPATCH_STOCK);
		if (EbookConstant.INVALID_SESSION == isValid)
			return new ModelAndView("sessionexp");
		if (EbookConstant.NOT_VALID_USER == isValid)
			return new ModelAndView("roleIssue");

		ProductStock productStock = new ProductStock();
		productStock.setProducts(productService.getMainProductList());
		productStock.setSubProducts(productService.getSubProductList());
		productStock.setDate(LocalDateTime.now().format(formatter));
		return new ModelAndView("dispatchStock", "productStock", productStock);
	}

	@PostMapping("dispatchStock")
	public ModelAndView postDispatchStock(HttpServletRequest request, @ModelAttribute ProductStock productStock) {
		ProductStock productStockObj = new ProductStock();
		productStockObj.setProducts(productService.getMainProductList());
		productStockObj.setSubProducts(productService.getSubProductList());
		productStockObj.setDate(LocalDateTime.now().format(formatter));
		try {
			Session session = userService.getSessionFromAttribute(request);
			int isValid = userService.sessionAndRoleCheck(session, EbookConstant.DISPATCH_STOCK);
			if (EbookConstant.INVALID_SESSION == isValid)
				return new ModelAndView("sessionexp");
			if (EbookConstant.NOT_VALID_USER == isValid)
				return new ModelAndView("roleIssue");
			if (productStock.getPackageType() != null) {
				productService.addDispatchProductStock(productStock, session.getUsername(),
						EbookConstant.DISPATCH_STOCK, session.getUserId());
				productStockObj.setMessage("success");
			}
		} catch (PackageUnitException pux) {
			productStockObj.setMessage("fail_pux");
			productStockObj.setPackageType(productStock.getPackageType());
			productStockObj.setTotalPackageCount(productStock.getTotalPackageCount());
			productStockObj.setNote(productStock.getNote());
		} catch (Exception e) {
			productStockObj.setMessage("fail");
			productStockObj.setPackageType(productStock.getPackageType());
			productStockObj.setTotalPackageCount(productStock.getTotalPackageCount());
			productStockObj.setNote(productStock.getNote());
		}
		return new ModelAndView("dispatchStock", "productStock", productStockObj);
	}

	@GetMapping("getSubProd")
	@ResponseBody
	public ResponseEntity<List<SubProduct>> getSubProd(HttpServletRequest request, HttpServletResponse response)
			throws IOException {
		String prodId = request.getParameter("prodId");
		List<SubProduct> tempProducts = productService.getSubProductList().get(Long.valueOf(prodId));
		return new ResponseEntity<List<SubProduct>>(tempProducts, HttpStatus.OK);
	}

	@GetMapping("getProdInventory")
	@ResponseBody
	public ResponseEntity<List<Inventory>> getProdInventory(HttpServletRequest request, HttpServletResponse response)
			throws IOException {
		Session session = (Session) request.getSession().getAttribute("session");
		if (session == null || userService.isSessionExpired(session.getUsername())) {
			return new ResponseEntity<List<Inventory>>(HttpStatus.BAD_GATEWAY);
		}
		if (session.getRole().equalsIgnoreCase("sa,a,as,ds") || session.getRole().equalsIgnoreCase("a,as,ds")) {
			String prodId = request.getParameter("prodId");
			List<Inventory> tempProducts = productService.getInventory(prodId);
			return new ResponseEntity<List<Inventory>>(tempProducts, HttpStatus.OK);
		}
		return new ResponseEntity<List<Inventory>>(HttpStatus.BAD_GATEWAY);
	}

	@GetMapping("addStockList")
	public ModelAndView addStockList(HttpServletRequest request) {
		AddOrDispatchList addOrDispatchList = new AddOrDispatchList();
		List<ProductStock> productStockList = new LinkedList<ProductStock>();
		try {

			int isValid = userService
					.superAdminRoleCheckAndForwardRequest(userService.getSessionFromAttribute(request));
			if (EbookConstant.INVALID_SESSION == isValid)
				return new ModelAndView("sessionexp");
			if (EbookConstant.NOT_VALID_USER == isValid)
				return new ModelAndView("roleIssue");

			String date = request.getParameter("date") == null ? LocalDateTime.now().format(formatter)
					: request.getParameter("date");
			String productId = request.getParameter("product") == null ? null : request.getParameter("product");
			
			if (!date.isEmpty() && productId != null) {
				int iproductId = Integer.valueOf(productId);
				productStockList = productService.getAddOrDispatchStockList(EbookConstant.ADD_STOCK, date,iproductId);
				addOrDispatchList.setDate(date);
			}else {
				productStockList = productService.getAddOrDispatchStockList(EbookConstant.ADD_STOCK, date);
				addOrDispatchList.setDate(date);
			}
			addOrDispatchList.setProduct(productId);
			addOrDispatchList.setProductStockList(productStockList);
			addOrDispatchList.setProducts(productService.getMainProductList());
		} catch (Exception e) {
			System.out.println("error");
		}

		return new ModelAndView("addStockList", "addOrDispatchList", addOrDispatchList);
	}

	@GetMapping("dispatchStockList")
	public ModelAndView dispatchStockList(HttpServletRequest request) {
		List<ProductStock> productStockList = new LinkedList<ProductStock>();
		AddOrDispatchList addOrDispatchList = new AddOrDispatchList();
		try {
			int isValid = userService
					.superAdminRoleCheckAndForwardRequest(userService.getSessionFromAttribute(request));
			if (EbookConstant.INVALID_SESSION == isValid)
				return new ModelAndView("sessionexp");
			if (EbookConstant.NOT_VALID_USER == isValid)
				return new ModelAndView("roleIssue");

			String date = request.getParameter("date") == null ? LocalDateTime.now().format(formatter)
					: request.getParameter("date");
			
			String productId = request.getParameter("product") == null ? null : request.getParameter("product");
			
			if (!date.isEmpty() && productId != null) {
				int iproductId = Integer.valueOf(productId);
				productStockList = productService.getAddOrDispatchStockList(EbookConstant.DISPATCH_STOCK, date, iproductId);
				addOrDispatchList.setDate(date);
			}else if (!date.isEmpty()) {
				productStockList = productService.getAddOrDispatchStockList(EbookConstant.DISPATCH_STOCK, date);
				addOrDispatchList.setDate(date);
			}
			
			addOrDispatchList.setProduct(productId);
			addOrDispatchList.setProductStockList(productStockList);
			addOrDispatchList.setProducts(productService.getMainProductList());
		} catch (Exception e) {
			System.out.println("error");
		}

		return new ModelAndView("dispatchStockList", "addOrDispatchList", addOrDispatchList);
	}

	@GetMapping("deleteAddedStockList")
	public ModelAndView deleteAddedStockList(HttpServletRequest request) {
		List<ProductStock> productStockList = new ArrayList<ProductStock>();
		AddOrDispatchList addOrDispatchList = new AddOrDispatchList();
		try {
			Session session = userService.getSessionFromAttribute(request);
			int isValid = userService.sessionAndRoleCheck(session, EbookConstant.ADD_STOCK);
			if (EbookConstant.INVALID_SESSION == isValid)
				return new ModelAndView("sessionexp");
			if (EbookConstant.NOT_VALID_USER == isValid)
				return new ModelAndView("roleIssue");

			String date = request.getParameter("date") == null ? LocalDateTime.now().format(formatter)
					: request.getParameter("date");
			if (!date.isEmpty()) {
				productStockList = productService.getAddOrDispatchStockListForDelete(EbookConstant.ADD_STOCK, date,
						true, session.getRole().equalsIgnoreCase("sa,a,as,ds"));
				addOrDispatchList.setDate(date);
			}
			addOrDispatchList.setProductStockList(productStockList);

		} catch (Exception e) {
			System.out.println("error");
		}

		return new ModelAndView("deleteAddStockList", "deleteAddedStockList", addOrDispatchList);
	}

	@GetMapping("deleteDispatchStockList")
	public ModelAndView deleteDispatchStockList(HttpServletRequest request) {
		List<ProductStock> productStockList = new LinkedList<ProductStock>();
		AddOrDispatchList addOrDispatchList = new AddOrDispatchList();
		try {
			Session session = userService.getSessionFromAttribute(request);
			int isValid = userService.sessionAndRoleCheck(session, EbookConstant.DISPATCH_STOCK);
			if (EbookConstant.INVALID_SESSION == isValid)
				return new ModelAndView("sessionexp");
			if (EbookConstant.NOT_VALID_USER == isValid)
				return new ModelAndView("roleIssue");

			String date = request.getParameter("date") == null ? LocalDateTime.now().format(formatter)
					: request.getParameter("date");
			if (!date.isEmpty()) {
				productStockList = productService.getAddOrDispatchStockListForDelete(EbookConstant.DISPATCH_STOCK, date,
						true, session.getRole().equalsIgnoreCase("sa,a,as,ds"));
				addOrDispatchList.setDate(date);
			}
			addOrDispatchList.setProductStockList(productStockList);

		} catch (Exception e) {
			System.out.println("error");
		}

		return new ModelAndView("deleteDispatchStockList", "deleteDispatchStockList", addOrDispatchList);
	}

	@GetMapping("deleteAddedStock")
	public ModelAndView deleteAddedStock(HttpServletRequest request) {
		String date = "";
		try {
			int isValid = userService.sessionAndRoleCheck(userService.getSessionFromAttribute(request),
					EbookConstant.ADD_STOCK);
			if (EbookConstant.INVALID_SESSION == isValid)
				return new ModelAndView("sessionexp");
			if (EbookConstant.NOT_VALID_USER == isValid)
				return new ModelAndView("roleIssue");

			date = productService.deleteAddedStock(request.getParameter("stockId"));
			date = date.split(" ")[0];
		} catch (DeleteRecordException e) {
			e.printStackTrace();
			return new ModelAndView("deleteAddedStockError");
		}

		catch (Exception e) {
			e.printStackTrace();
		}
		return new ModelAndView("forward:deleteAddedStockList?date=" + date);
	}

	@GetMapping("deleteDispatchStock")
	public ModelAndView deleteDispatchStock(HttpServletRequest request) {
		String date = "";
		try {
			int isValid = userService.sessionAndRoleCheck(userService.getSessionFromAttribute(request),
					EbookConstant.DISPATCH_STOCK);
			if (EbookConstant.INVALID_SESSION == isValid)
				return new ModelAndView("sessionexp");
			if (EbookConstant.NOT_VALID_USER == isValid)
				return new ModelAndView("roleIssue");

			date = productService.deleteDispatchStock(request.getParameter("stockId"));
			date = date.split(" ")[0];
		} catch (Exception e) {
			e.printStackTrace();
		}
		return new ModelAndView("forward:deleteDispatchStockList?date=" + date);
	}
}
