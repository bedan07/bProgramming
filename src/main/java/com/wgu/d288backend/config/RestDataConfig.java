package com.wgu.d288backend.config;

import com.wgu.d288backend.entities.Vacation;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;
import org.springframework.data.rest.webmvc.config.RepositoryRestConfigurer;
import org.springframework.web.servlet.config.annotation.CorsRegistry;

@Configuration
public class RestDataConfig implements RepositoryRestConfigurer {

    @Override
    public void configureRepositoryRestConfiguration(RepositoryRestConfiguration config, CorsRegistry cors) {

        // These are commented out (//) because you haven't created these files yet.
        // We will uncomment them later as you build the other classes.
        // config.exposeIdsFor(Country.class);
        // config.exposeIdsFor(Customer.class);
        // config.exposeIdsFor(Division.class);
        // config.exposeIdsFor(Excursion.class);

        // This one works because you created Vacation.java!
        config.exposeIdsFor(Vacation.class);

        config.setDefaultPageSize(Integer.MAX_VALUE);
        config.setMaxPageSize(Integer.MAX_VALUE);
    }
}