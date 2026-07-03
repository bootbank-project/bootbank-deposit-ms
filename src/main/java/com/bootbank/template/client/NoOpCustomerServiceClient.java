package com.bootbank.template.client;

import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.stereotype.Component;


@Component
@ConditionalOnMissingBean(CustomerServiceClient.class)
public class NoOpCustomerServiceClient implements CustomerServiceClient {

    @Override
    public boolean customerExists(String cif) {
        return true;
    }
}
