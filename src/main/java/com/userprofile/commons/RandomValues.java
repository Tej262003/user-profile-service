package com.userprofile.commons;

import org.springframework.stereotype.Component;
import java.util.UUID;
import java.util.logging.Logger;

@Component
public class RandomValues implements IRandomValues {

    private static final Logger logger = Logger.getLogger(RandomValues.class.getName());

    @Override
    public String generateUserId() {
        String uuid = UUID.randomUUID().toString().replaceAll("[^a-zA-Z0-9]", "");
        String userId = "U" + uuid.substring(0, Math.min(uuid.length(), 19));
        logger.info("Generated User ID: " + userId);
        return userId;
    }
}
