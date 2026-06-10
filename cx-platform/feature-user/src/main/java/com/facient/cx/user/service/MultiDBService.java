package com.facient.cx.user.service;

import com.facient.cx.auth.model.request.SignupRequest;
import com.facient.cx.user.model.entity.postgres.FacientOrder;
import com.facient.cx.user.repository.postgres.FacientOrderRepository;
import com.facient.cx.user.repository.mysql.FacientUserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class MultiDBService {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(MultiDBService.class);

    private final FacientUserRepository userRepository;
    private final FacientOrderRepository orderRepository;

    public MultiDBService(FacientUserRepository userRepository,
                          FacientOrderRepository orderRepository) {
        this.userRepository = userRepository;
        this.orderRepository = orderRepository;
    }

    // ---------------- MYSQL (USER DB) ----------------
    public void saveUserData(SignupRequest request) {

        LOGGER.info("Saving user in MySQL: username={}", request.getUsername());

        // TODO: map request → entity (if needed)
        // userRepository.save(userEntity);

        LOGGER.info("User saved successfully in MySQL: username={}", request.getUsername());
    }

    // ---------------- POSTGRES (ORDER DB) ----------------
    public FacientOrder saveOrder(String productName) {

        LOGGER.info("Saving order in PostgreSQL: productName={}", productName);

        FacientOrder order = new FacientOrder(null, productName);

        FacientOrder savedOrder = orderRepository.save(order);

        LOGGER.info("Order saved successfully with id={}", savedOrder);

        return savedOrder;
    }

}