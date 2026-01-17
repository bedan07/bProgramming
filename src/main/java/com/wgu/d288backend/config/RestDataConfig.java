package com.wgu.d288backend.config;

import com.wgu.d288backend.entities.Vacation;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;
import org.springframework.data.rest.webmvc.config.RepositoryRestConfigurer;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import com.wgu.d288backend.entities.*;

@Configuration
public class RestDataConfig implements RepositoryRestConfigurer {

    @Override
    public void configureRepositoryRestConfiguration(RepositoryRestConfiguration config, CorsRegistry cors) {

        config.exposeIdsFor(Country.class);
        config.exposeIdsFor(Division.class);
        config.exposeIdsFor(Customer.class);
        config.exposeIdsFor(Vacation.class);
        config.exposeIdsFor(Excursion.class);
        config.exposeIdsFor(Cart.class);
        config.exposeIdsFor(CartItem.class);

        config.setDefaultPageSize(Integer.MAX_VALUE);
        config.setMaxPageSize(Integer.MAX_VALUE);
    }
}