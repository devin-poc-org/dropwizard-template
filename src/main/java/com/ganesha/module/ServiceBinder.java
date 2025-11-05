package com.ganesha.module;

import com.ganesha.service.userService.IUserService;
import com.ganesha.service.userService.UserService;
import org.glassfish.hk2.utilities.binding.AbstractBinder;

import jakarta.inject.Singleton;

public class ServiceBinder extends AbstractBinder {
    @Override
    protected void configure() {
        bind(UserService.class).to(IUserService.class).in(Singleton.class);
    }
}
