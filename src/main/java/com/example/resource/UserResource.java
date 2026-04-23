package com.example.resource;

import com.example.lib.LoggingUtil;
import com.example.model.UserData;
import com.example.service.SOAPService;
import com.example.service.UserService;

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/users")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class UserResource {

    @Inject
    UserService userService;

    @Inject
    SOAPService soapService;

    @GET
    public Object getAll() {
        LoggingUtil.log("Incoming GET request", "Fetch all users");
        Object response = userService.getAllUsers();
        LoggingUtil.log("Final response", response);
        return response;
    }

    @GET
    @Path("/{id}")
    public UserData getById(@PathParam("id") Long id) {
        LoggingUtil.log("Incoming GET request", id);
        UserData user = userService.getUser(id);
        LoggingUtil.log("Final response", user);
        return user;
    }

    @POST
    public UserData create(UserData user) {
        LoggingUtil.log("Incoming request", user);
        UserData response = userService.createUser(user);
        LoggingUtil.log("Final response", response);
        return response;
    }

    @POST
@Path("/soap")
public String createViaSoap(UserData user) {

    LoggingUtil.log("Incoming request", user);

    // Use user.id or any number for SOAP
    String backendResponse = soapService.callSoapService("123");

    LoggingUtil.log("Backend response", backendResponse);

    return backendResponse;
}
    @DELETE
@Path("/{id}")
public String deleteUser(@PathParam("id") Long id) {

    LoggingUtil.log("Incoming DELETE request", id);

    userService.deleteUser(id);

    String response = "User deleted successfully";

    LoggingUtil.log("Final response", response);

    return response;
}
@PUT
@Path("/{id}")
public UserData updateUser(@PathParam("id") Long id, UserData user) {

    LoggingUtil.log("Incoming PUT request", user);

    UserData response = userService.updateUser(id, user);

    LoggingUtil.log("Final response", response);

    return response;
}
}