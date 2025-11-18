package com.ganesha.module;

import com.codahale.metrics.MetricRegistry;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ganesha.DWConfiguration;
import com.ganesha.dao.UserDAO;
import com.ganesha.service.userService.DbUserService;
import com.ganesha.service.userService.IUserService;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import io.dropwizard.jdbi.DBIFactory;
import io.dropwizard.setup.Environment;
import org.skife.jdbi.v2.DBI;

import javax.inject.Inject;
import javax.inject.Singleton;

@Singleton
public class ServiceModule extends AbstractModule {

    private final ObjectMapper objectMapper;
    private final MetricRegistry metricRegistry;
    private final Environment environment;
    private final DWConfiguration configuration;

    @Inject
    public ServiceModule(ObjectMapper objectMapper, MetricRegistry metricRegistry, 
                        Environment environment, DWConfiguration configuration) {
        this.objectMapper = objectMapper;
        this.metricRegistry = metricRegistry;
        this.environment = environment;
        this.configuration = configuration;
    }

    @Override
    protected void configure() {
        bind(ObjectMapper.class).toInstance(objectMapper);
        bind(Environment.class).toInstance(environment);
        bind(DWConfiguration.class).toInstance(configuration);
    }

    @Provides
    @Singleton
    public MetricRegistry provideMetricRegistry() {
        return metricRegistry;
    }

    @Provides
    @Singleton
    public DBI provideDBI() throws Exception {
        final DBIFactory factory = new DBIFactory();
        return factory.build(environment, configuration.getDataSourceFactory(), "h2");
    }

    @Provides
    @Singleton
    public UserDAO provideUserDAO(DBI dbi) {
        return dbi.onDemand(UserDAO.class);
    }

    @Provides
    @Singleton
    public IUserService provideUserService(UserDAO userDAO) {
        return new DbUserService(userDAO);
    }

}
