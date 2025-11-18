package com.ganesha.resources;

import com.ganesha.model.User;
import com.ganesha.service.userService.IUserService;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;
import java.util.Optional;

/**
 * Created by bhargav.naik on 13/09/16.
 */

@Path("/v1/user")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class UserResource {

    private final IUserService userService;

    @Inject
    public UserResource(IUserService userService){
        this.userService = userService;
    }

    @GET
    @Path("{id}")
    public Response getUser(@PathParam("id") String id){
        Optional<User> user = userService.get(id);
        if (user.isPresent()) {
            return Response.ok().entity(user.get()).build();
        } else {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("{\"error\": \"User not found\"}")
                    .build();
        }
    }

    @GET
    public Response getAllUsers(){
        List<User> users = userService.getAll();
        return Response.ok().entity(users).build();
    }

    @POST
    public Response createUser(User user){
        User createdUser = userService.create(user);
        return Response.status(Response.Status.CREATED).entity(createdUser).build();
    }

    @PUT
    @Path("{id}")
    public Response updateUser(@PathParam("id") String id, User user){
        User updatedUser = userService.update(id, user);
        if (updatedUser != null) {
            return Response.ok().entity(updatedUser).build();
        } else {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("{\"error\": \"User not found\"}")
                    .build();
        }
    }

    @DELETE
    @Path("{id}")
    public Response deleteUser(@PathParam("id") String id){
        boolean deleted = userService.delete(id);
        if (deleted) {
            return Response.noContent().build();
        } else {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("{\"error\": \"User not found\"}")
                    .build();
        }
    }

}
