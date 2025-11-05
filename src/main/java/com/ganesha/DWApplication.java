package com.ganesha;

import com.ganesha.resources.UserResource;
import com.ganesha.service.userService.IUserService;
import com.ganesha.service.userService.UserService;
import io.dropwizard.core.Application;
import io.dropwizard.core.setup.Bootstrap;
import io.dropwizard.core.setup.Environment;

import java.text.SimpleDateFormat;

public class DWApplication extends Application<DWConfiguration> {

    public static final String ISO8601_FORMAT = "yyyy-MM-dd'T'HH:mm:ss";

    public static void main(final String[] args) throws Exception {
        new DWApplication().run(args);
    }

    @Override
    public String getName() {
        return "dropwizard-template";
    }

    @Override
    public void initialize(final Bootstrap<DWConfiguration> bootstrap) {
        bootstrap.getObjectMapper().setDateFormat(new SimpleDateFormat(ISO8601_FORMAT));
    }

    @Override
    public void run(final DWConfiguration configuration,
                    final Environment environment) {
        final IUserService userService = new UserService();
        
        final UserResource userResource = new UserResource(userService);
        environment.jersey().register(userResource);
    }

}
