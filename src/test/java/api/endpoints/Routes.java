package api.endpoints;

// first we have to create a Route file where we have to maintain a all request urls for further multiples time uses in under api.endpoints
// Second time we have to create a UserEndPoints where we have to maintain a all user end points in under api.endpoints
// Then we have to create a paylod (user.java) in under api,payload.
// Then we have to create a testCases in under api.test


/* chainning processs
Swagger URI --> https://petstore.swagger.io

Create user (Post) : https://petstore.swagger.io/v2/user
Get user (Get): https://petstore.swagger.io/v2/user/{username}
Update user (Put): https://petstore.swagger.io/v2/user/{username}
Delete user (Delete): https://petstore.swagger.io/v2/user/{username}
*/

public class Routes {
	//public Static means use this class from anywhere means from other package/class also
    public static String base_url = "https://petstore.swagger.io/v2";  // this is a base url only means main url which is same for all urls except path.

    // User API module
    public static String post_url = base_url +"/user";
    public static String get_url  = base_url +"/user/{username}";
    public static String update_url = base_url + "/user/{username}";
    public static String delete_url = base_url + "/user/{username}";

    // Store module
    // Here you will create Store module URLs

    // Pet module
    // Here you will create Pet module URLs
}
