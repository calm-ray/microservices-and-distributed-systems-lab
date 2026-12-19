package org.example.customer;

import lombok.AllArgsConstructor;
import org.example.clients.fraud.FraudCheckHistoryResponse;
import org.example.clients.fraud.FraudClient;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final FraudClient fraudClient;

    public void registerUser(CustomerRegistrationRequest request) {
        Customer customer = Customer.builder()
                .firstName(request.firstName())
                .lastName(request.lastName())
                .email(request.email())
                .build();
        customerRepository.saveAndFlush(customer);

        FraudCheckHistoryResponse fraudCheckHistoryResponse = fraudClient.isFraudster(customer.getId());

        if(fraudCheckHistoryResponse.isFraudster()) {
            throw new IllegalStateException("fraudster");
        }
    }
}
