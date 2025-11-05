package com.ganesha.resources;

import com.ganesha.service.userService.IUserService;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

/**
 * Created by bhargav.naik on 13/09/16.
 */

@Path("/v1/user")
@Produces(MediaType.APPLICATION_JSON)
public class UserResource {

    private final IUserService userService;

    @Inject
    public UserResource(IUserService userService){
        this.userService = userService;
    }

    @GET
    @Path("{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response getUser(@PathParam("id") String id){
        return Response.ok().entity(String.format("You asked for user with id :: %s", userService.get(id))).build();
    }

}
