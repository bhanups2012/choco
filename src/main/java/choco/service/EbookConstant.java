/**
 * 
 */
package choco.service;

/**
 * @author bkhushwaha
 *
 */
public class EbookConstant {

	public static String SUPER_ADMIN = "sa,a,as,ds";
	public static String ADMIN = "a,as,ds";
	public static String ADD_STOCK_USER = "as";
	public static String DISPATCH_STOCK_USER = "ds";

	public static String SUPER_ADMIN_DISPLAY = "SUPER_ADMIN";
	public static String ADMIN_DISPLAY = "ADMIN";
	public static String ADD_STOCK_USER_DISPLAY = "ADD_STOCK_USER";
	public static String DISPATCH_STOCK_USER_DISPLAY = "DISPATCH_STOCK_USER";

	public static int ADD_STOCK = 1;
	public static int DISPATCH_STOCK = 2;

	public static int IS_ACTIVE = 1;
	public static int IN_ACTIVE = 0;

	public static String SESSION = "session";

	public static int INVALID_SESSION = 1;
	public static int NOT_VALID_USER = 2;

	public static int VALID_USER = 0;
	public static String NOT_ALLOWED_TO_DELETE = "na";
	public static String DELETE_ALLOWED = "da";

	public static boolean DELETE_OPERATION_FALSE = false;
	public static boolean DELETE_OPERATION_TRUE = true;

	public static int DELETE_WEIGHT = 0;

	public static int PACKAGE_CRATE = 1;
	public static int PACKAGE_BOX = 2;
	public static int PACKAGE_BUCKET = 3;

	public static String S_PACKAGE_CRATE = "1";
	public static String S_PACKAGE_BOX = "2";
	public static String S_PACKAGE_BUCKET = "3";
	
	public static int TIME_TO_ALLOW_DELETE_HOUR = 1;
}
