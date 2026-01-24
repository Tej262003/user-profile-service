package com.userprofile.commons;

import org.springframework.stereotype.Component;

import java.util.logging.Logger;

@Component
public interface IRandomValues {
    String generateUserId();
}
