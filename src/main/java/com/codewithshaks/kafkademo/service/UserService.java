package com.codewithshaks.kafkademo.service;

import com.codewithshaks.kafkademo.config.KafkaTopicConfig;
import com.codewithshaks.kafkademo.dto.UserRegistrationRequest;
import com.codewithshaks.kafkademo.dto.UserResponse;
import com.codewithshaks.kafkademo.entity.UserEntity;
import com.codewithshaks.kafkademo.events.UserRegisteredEvent;
import com.codewithshaks.kafkademo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    public UserResponse registerUser(UserRegistrationRequest request) {

        // 1. Create user entity and populate fields
        UserEntity user = new UserEntity();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword()); // TODO: hash later

        // 2. Save in MySQL
        UserEntity savedUser = userRepository.save(user);

        // 3. Create Kafka event object (no password included)
        UserRegisteredEvent event = new UserRegisteredEvent(
                savedUser.getUserid(),
                savedUser.getUsername(),
                savedUser.getEmail()
        );

        // 4. Publish event to Kafka
        kafkaTemplate.send(
                KafkaTopicConfig.USER_REGISTERED_TOPIC,
                savedUser.getUserid().toString(),
                event
        );

        // 5. Return response to controller
        return new UserResponse(
                savedUser.getUserid(),
                savedUser.getUsername(),
                savedUser.getEmail()
        );
    }
}
